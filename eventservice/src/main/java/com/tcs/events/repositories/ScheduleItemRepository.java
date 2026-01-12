package com.tcs.events.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.events.entities.ScheduleItem;

public interface ScheduleItemRepository extends JpaRepository<ScheduleItem,Long> {
	List<ScheduleItem> findByEventId(Long eventId);
}
