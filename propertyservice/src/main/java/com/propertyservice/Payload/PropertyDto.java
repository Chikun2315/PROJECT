package com.propertyservice.Payload;

import java.util.List;

public class PropertyDto {
	
	
	private long id;
	private String name;
	private int noOfRooms;
	private int noOfBeds;
	private int noOfBathRooms;
	private int noOfGuestAllowed;
	private String Area;
	private String city;
	private String State;
	
	private List<RoomsDto> rooms;
	private List<String> imageUrls;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNoOfRooms() {
		return noOfRooms;
	}
	public void setNoOfRooms(int noOfRooms) {
		this.noOfRooms = noOfRooms;
	}
	public int getNoOfBeds() {
		return noOfBeds;
	}
	public void setNoOfBeds(int noOfBeds) {
		this.noOfBeds = noOfBeds;
	}
	public int getNoOfBathRooms() {
		return noOfBathRooms;
	}
	public void setNoOfBathRooms(int noOfBathRooms) {
		this.noOfBathRooms = noOfBathRooms;
	}
	public int getNoOfGuestAllowed() {
		return noOfGuestAllowed;
	}
	public void setNoOfGuestAllowed(int noOfGuestAllowed) {
		this.noOfGuestAllowed = noOfGuestAllowed;
	}
	public String getArea() {
		return Area;
	}
	public void setArea(String area) {
		Area = area;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return State;
	}
	public void setState(String state) {
		State = state;
	}
	public List<RoomsDto> getRooms() {
		return rooms;
	}
	public void setRooms(List<RoomsDto> rooms) {
		this.rooms = rooms;
	}
	public List<String> getImageUrls() {
		return imageUrls;
	}
	public void setImageUrls(List<String> imageUrls) {
		this.imageUrls = imageUrls;
	}
	
	
	
	
	

}
