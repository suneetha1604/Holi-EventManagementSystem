package com.tcs.events.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.events.dto.request.ScheduleItemRequestDTO;
import com.tcs.events.dto.response.ScheduleItemResponseDTO;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.services.ScheduleItemService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/schedules")
public class ScheduleItemRestController {

    private final ScheduleItemService scheduleService;

    public ScheduleItemRestController(ScheduleItemService scheduleService) {
		super();
		this.scheduleService = scheduleService;
	}

	@PostMapping
    public ResponseEntity<ScheduleItemResponseDTO> createSchedule(
            @Valid @RequestBody ScheduleItemRequestDTO dto,
            @RequestHeader("X-User-Role") String role
            ) {
		
		validateAdmin(role);
        return new ResponseEntity<>(scheduleService.createSchedule(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScheduleItemResponseDTO> updateSchedule(
            @PathVariable Long id,
            @Valid @RequestBody ScheduleItemRequestDTO dto,
            @RequestHeader("X-User-Role") String role) {
    	
    	validateAdmin(role);
        return ResponseEntity.ok(scheduleService.updateSchedule(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id,
    		@RequestHeader("X-User-Role") String role) {
    	
    	validateAdmin(role);
        scheduleService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<ScheduleItemResponseDTO>> getSchedulesByEvent(
            @PathVariable Long eventId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByEvent(eventId));
    }
    
    private void validateAdmin(String role) {
		if (!"ADMIN".equalsIgnoreCase(role)) {
			throw new BusinessException("ADMIN role required");
		}
	}
}
