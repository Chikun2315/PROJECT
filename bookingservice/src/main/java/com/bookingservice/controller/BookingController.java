package com.bookingservice.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookingservice.Entity.BookingDate;
import com.bookingservice.Entity.Bookings;
import com.bookingservice.Repository.BookingDateRepository;
import com.bookingservice.Repository.BookingRepository;
import com.bookingservice.client.PropertyClient;
import com.bookingservice.dto.APIResponse;
import com.bookingservice.dto.BookingDto;
import com.bookingservice.dto.PropertyDto;
import com.bookingservice.dto.RoomAvailability;
import com.bookingservice.dto.Rooms;

@RestController
@RequestMapping("/api/v1/booking")
public class BookingController {
	
	@Autowired
	private PropertyClient propertyClient;
	@Autowired
	private BookingRepository bookingRepository;
	@Autowired
	private BookingDateRepository bookingDateRepository;
	
	@PostMapping("/add-to-cart")
	public APIResponse<List<String>> cart(
			@RequestBody BookingDto bookingDto
			){
		
		Optional<RoomAvailability> matchedRoom = java.util.Optional.empty();
		
		
		APIResponse<List<String>> apiResponse = new APIResponse<>();
		
		
		List<String> messages = new ArrayList<>();
		
		
		APIResponse<PropertyDto> response = propertyClient.getPropertyById(bookingDto.getPropertyId());
		APIResponse<Rooms> roomType = propertyClient.getRoomType(bookingDto.getRoomId());
		APIResponse<List<RoomAvailability>> totalRoomsAvailable = propertyClient.getTotalRoomsAvailable(bookingDto.getRoomId());
		List<RoomAvailability> availableRooms = totalRoomsAvailable.getData();
		
		
		//Logic for checking room availability based on date and count
		
		for(LocalDate date:bookingDto.getDate()) {
			
			boolean isAvailable = 
					availableRooms.stream()
					.anyMatch(ra->ra.getAvailableDate().equals(date) && ra.getAvailableCount()>0);
			
			
			
		System.out.println("date "+date +"avalible " +isAvailable);
			
			
			if(!isAvailable) {
				
				messages.add("Room is not avalible on "+date );
				apiResponse.setMessage("Sold out");
				apiResponse.setStatusCode(500);
				apiResponse.setData(messages);
				
				return apiResponse;
			}
			
			
			// we are getting the room is available or not, now get the id if it is available
			
			matchedRoom = availableRooms.stream()
				    .filter(ra -> ra.getAvailableDate().equals(date) && ra.getAvailableCount() > 0)
				    .findFirst();
			  
			  
			  
			  
		}
		
		
		
		// if booking will happen save it with booking table as status pending
		Bookings booking = new Bookings();
		booking.setName(bookingDto.getName());
		booking.setMobile(bookingDto.getMobile());
		booking.setEmail(bookingDto.getEmail());

		booking.setPropertyName(response.getData().getName());
		
		booking.setStatus("pending"); // status is pending 
		
		//price count 
		booking.setTotalPrice(roomType.getData().getBasePrice()*bookingDto.getTotalNigths());
		Bookings savedBooking = bookingRepository.save(booking);
		
		for(LocalDate date: bookingDto.getDate()) {
			BookingDate  bookingDate = new BookingDate();
			bookingDate.setDate(date);
			bookingDate.setBookings(savedBooking);
			BookingDate savedBookingDate = bookingDateRepository.save(bookingDate);
			
			
			if(savedBookingDate!=null) {
				
				propertyClient.updateRoomCount(matchedRoom.get().getId(), date);
			}
			
			
			// call to update room count using feign client 
			
			
			
			
	}
		
		
		return null;
	}
	
}
