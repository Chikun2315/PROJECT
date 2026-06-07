package com.propertyservice.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.propertyservice.Constants.AppConstants;
import com.propertyservice.Entity.Area;
import com.propertyservice.Entity.City;
import com.propertyservice.Entity.Property;
import com.propertyservice.Entity.PropertyPhotos;
import com.propertyservice.Entity.RoomAvailability;
import com.propertyservice.Entity.Rooms;
import com.propertyservice.Entity.State;
import com.propertyservice.Payload.APIResponse;
import com.propertyservice.Payload.EmailRequest;
import com.propertyservice.Payload.PropertyDto;
import com.propertyservice.Payload.RoomsDto;
import com.propertyservice.Repository.*;

@Service
public class PropertyService {

	@Autowired
	private PropertyRepository propertyRepository;
	@Autowired
	private CityRepository cityRepository;
	@Autowired
	private AreaRepositoty areaRepository;
	@Autowired
	private StateRepository stateRepository;
	@Autowired
	private RoomsRepository roomsRepository;

	@Autowired
	private s3Service s3service;

	@Autowired
	private PropertyPhotosRepository photosRepository;

	@Autowired
	private KafkaTemplate<String, EmailRequest> kafkaTemplate;

	@Autowired
	private RoomsAvailabilityRepository avalibilityRepository;

	public Property addProperty(PropertyDto propertyDto, MultipartFile[] multipartFile) {

		String cityName = propertyDto.getCity();
		City city = cityRepository.findByName(cityName);

		String areaName = propertyDto.getArea();
		Area area = areaRepository.findByName(areaName);

		String stateName = propertyDto.getState();
		State state = stateRepository.findByName(stateName);

		Property property = new Property();

		
		
		
		property.setName(propertyDto.getName());
		property.setNoOfBathRooms(propertyDto.getNoOfBathRooms());
		property.setNoOfBeds(propertyDto.getNoOfBeds());
		property.setNoOfGuestAllowed(propertyDto.getNoOfGuestAllowed());

		property.setArea(area);
		property.setCity(city);
		property.setState(state);

		Property savedProperty = propertyRepository.save(property);

		/////////////////////////////////////////////////////////////////////////
		// code for saving the room
		for (RoomsDto roomsDto : propertyDto.getRooms()) {

			Rooms rooms = new Rooms();

			rooms.setProperty(savedProperty);
			rooms.setBasePrice(roomsDto.getBasePrice());
			rooms.setRoomType(roomsDto.getRoomType());
			roomsRepository.save(rooms);

		}

		// Code to send the email by using kafka
//		EmailRequest request = new EmailRequest("sankarsanasahoo69@gmail.com","Property Added Sucessfully","your property is live now");
//		
//		kafkaTemplate.send(AppConstants.TOPIC, request);
//		

		////////////////////////////////////////////////////////////
		// s3 photo uploading
		//////////////////////////

//	List<String> fileUrls = s3service.uploadFiles(multipartFile);
//	for(String url:fileUrls) {
//		PropertyPhotos photos = new PropertyPhotos();
//		photos.setUrl(url);
//		photos.setProperty(savedProperty);
//		photosRepository.save(photos);
//		
//	}

		return savedProperty;

	}

	// search property by name and date 

	public APIResponse searchProperty(String name, LocalDate date) {

		List<Property> properties = propertyRepository.searchProperty(name, date);
		APIResponse<List<Property>> response = new APIResponse<>();
		response.setMessage("search result");
		response.setStatusCode(200);
		response.setData(properties);

		return response;

	}
	
	// ✅ Find property by ID and return propertyDto
	
	
	public APIResponse<PropertyDto> findPropertyById(long id) {
		APIResponse<PropertyDto> response = new APIResponse<>();
		PropertyDto dto = new PropertyDto();
		Optional<Property> opProp = propertyRepository.findById(id);
		if (opProp.isPresent()) {

			 Property prop = opProp.get();

			dto.setArea(prop.getArea().getName());
			dto.setCity(prop.getCity().getName());
			dto.setState(prop.getState().getName());
			
			List<Rooms> rooms = prop.getRooms();

			List<RoomsDto> roomsDto = new ArrayList<>();

			for (Rooms room : rooms) {
				RoomsDto roomDto = new RoomsDto();
				BeanUtils.copyProperties(room, roomsDto);
				roomsDto.add(roomDto); 
			}
			dto.setRooms(roomsDto);
			BeanUtils.copyProperties(prop, dto);
			response.setMessage("Matching records are ");
			response.setStatusCode(200);
			response.setData(dto);

			return response;
		}

		return null;
	}

	public List<RoomAvailability> getTotalRoomsAvailable(long id) {
		return avalibilityRepository.findByRoomId(id);

	}
	public Rooms getRoomById(long id) {
		return roomsRepository.findById(id).get();
	}

	

}
