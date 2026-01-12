package com.tcs.events.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.events.entities.Venue;

public interface VenueRepository extends JpaRepository<Venue, Long> {
	
	List<Venue> findByCityIgnoreCase(String city);

	boolean existsByNameAndCity(String name, String city);
}
