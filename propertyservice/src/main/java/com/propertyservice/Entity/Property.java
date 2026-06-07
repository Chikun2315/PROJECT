package com.propertyservice.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name="property")
public class Property {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name="name_of_prop")
	private String name;
	
	@Column(name="no_of_beds")
	private int noOfBeds;
	
	@Column(name="no_of_bathrooms")
	private int noOfBathRooms;
	
	@Column(name="no_of_guest_allowed")
	private int noOfGuestAllowed;
	
	@ManyToOne
	@JoinColumn(name="city_name")
	private City city;
	
	
	@ManyToOne
	@JoinColumn(name="area_name")
	private Area area;
	
	@ManyToOne
	@JoinColumn(name="state_name")
	private State state;
	
	@OneToMany(mappedBy = "property")
	@JsonManagedReference
	private List<Rooms> rooms;

	// + getter and setter

	
	
	public List<Rooms> getRooms() {
		return rooms;
	}
	public void setRooms(List<Rooms> rooms) {
		this.rooms = rooms;
	}
	public City getCity() {
		return city;
	}
	public void setCity(City city) {
		this.city = city;
	}
	public Area getArea() {
		return area;
	}
	public void setArea(Area area) {
		this.area = area;
	}
	public State getState() {
		return state;
	}
	public void setState(State state) {
		this.state = state;
	}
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
	
	
	
	
	
	
	
}
