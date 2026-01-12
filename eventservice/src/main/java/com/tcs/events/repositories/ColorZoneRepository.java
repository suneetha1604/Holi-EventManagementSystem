package com.tcs.events.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.events.entities.ColorZone;

public interface ColorZoneRepository extends JpaRepository<ColorZone, Long> {
	List<ColorZone> findByEventId(Long eventId);

	boolean existsByZoneNameAndEventId(String zoneName, Long eventId);
}
