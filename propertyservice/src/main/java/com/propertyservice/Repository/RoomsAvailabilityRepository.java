package com.propertyservice.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.propertyservice.Entity.RoomAvailability;

public interface RoomsAvailabilityRepository extends JpaRepository<RoomAvailability, Long> {

	public List<RoomAvailability> findByRoomId(long id);
	
	
	@Query("Select ra from RoomAvailability ra where ra.id=:id and ra.availableDate=:date")
	public RoomAvailability getRooms(@Param("id")long id,@Param("date") LocalDate date);
	
}
