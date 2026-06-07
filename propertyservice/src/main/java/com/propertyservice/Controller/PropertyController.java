package com.propertyservice.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.propertyservice.Entity.Property;
import com.propertyservice.Entity.RoomAvailability;
import com.propertyservice.Entity.Rooms;
import com.propertyservice.Payload.APIResponse;
import com.propertyservice.Payload.PropertyDto;
import com.propertyservice.Repository.RoomsAvailabilityRepository;
import com.propertyservice.Service.PropertyService;

import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/property")
public class PropertyController {

	@Autowired
	private PropertyService propertyService;
	@Autowired
	private RoomsAvailabilityRepository roomsAvailabilityRepository;

	private final ObjectMapper objectMapper = new ObjectMapper(); // Reuse ObjectMapper

	@PostMapping(value = "/add-property", consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
			produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<APIResponse<Property>> addProperty(@RequestParam("properties") String json,
			@RequestParam("files") MultipartFile[] files) {

		try {
			// Convert JSON string to DTO
			PropertyDto propertyDto = objectMapper.readValue(json, PropertyDto.class);

			// Save property
			Property savedProperty = propertyService.addProperty(propertyDto, files);

			// Prepare response
			APIResponse<Property> response = new APIResponse<>();
			response.setMessage("Property added successfully");
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setData(savedProperty);

			return new ResponseEntity<>(response, HttpStatus.CREATED);

		} catch (Exception e) {
			// Handle error in JSON conversion or service failure
			APIResponse<String> errorResponse = new APIResponse<>();
			errorResponse.setMessage("Invalid input or server error");
			errorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
			errorResponse.setData(e.getMessage());

			return new ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST);
		}

	}

	// search controller

	@GetMapping("/search-property")
	public APIResponse searchProperty(@RequestParam String name,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date

	) {

		APIResponse response = propertyService.searchProperty(name, date);

		return response;
	}

	@GetMapping("/property-id")
	public APIResponse<PropertyDto> getPropertyById(@RequestParam long id) {
		APIResponse<PropertyDto> response = propertyService.findPropertyById(id);

		return response;
	}

	@GetMapping("/room-available-room-id")
	public APIResponse<List<RoomAvailability>> getTotalRoomsAvailable(@RequestParam long id) {
		List<RoomAvailability> totalRooms = propertyService.getTotalRoomsAvailable(id);

		APIResponse<List<RoomAvailability>> response = new APIResponse<>();
		response.setMessage("Total rooms");
		response.setStatusCode(200);
		response.setData(totalRooms);
		return response;
	}

	@GetMapping("/room-id")
	public APIResponse<Rooms> getRoomType(@RequestParam long id) {
		Rooms room = propertyService.getRoomById(id);

		APIResponse<Rooms> response = new APIResponse<>();
		response.setMessage("Total rooms");
		response.setStatusCode(200);
		response.setData(room);
		return response;
	}
	
	@Transactional
	@PutMapping("/updateRoomCount")
	public APIResponse<Boolean> updateRoomCount(@RequestParam long id,@RequestParam LocalDate date){
		
		APIResponse<Boolean> response = new APIResponse<>();
		RoomAvailability roomsAvalible = roomsAvailabilityRepository.getRooms(id, date);
		int count = roomsAvalible.getAvailableCount();
		if(count>0) {
			roomsAvailabilityRepository.save(roomsAvalible);
			roomsAvalible.setAvailableCount(count-1);
			response.setMessage("updated");
			response.setStatusCode(200);
			response.setData(true);
			
			return response;
			
		}else {
			response.setMessage("no avalibility");
			response.setStatusCode(500);
			response.setData(false);
			return response;	
			
		}
		
	}
	
	
	
	
	
	
	

}
