package com.tcs.events.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.events.dto.request.EventRequestDTO;
import com.tcs.events.dto.request.SeatReleaseRequestDTO;
import com.tcs.events.dto.request.SeatReserveRequestDTO;
import com.tcs.events.dto.response.EventResponseDTO;
import com.tcs.events.dto.response.SeatReleaseResponseDTO;
import com.tcs.events.dto.response.SeatReserveResponseDTO;
import com.tcs.events.dto.response.SimpleEventResponseDTO;
import com.tcs.events.dto.response.ZonePriceResponseDTO;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.services.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/events")
public class EventRestController {

	public EventRestController(EventService eventService) {
		super();
		this.eventService = eventService;
	}

	private final EventService eventService;

	@PostMapping
	public ResponseEntity<EventResponseDTO> createEvent(
			@Valid @RequestBody EventRequestDTO dto,
			@RequestHeader("X-User-Role") String role) {
		validateAdmin(role);
		return new ResponseEntity<>(eventService.createEvent(dto), HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<EventResponseDTO> updateEvent(
			@PathVariable Long id, 
			@Valid @RequestBody EventRequestDTO dto,
			@RequestHeader("X-User-Role") String role) {

		validateAdmin(role);
		return ResponseEntity.ok(eventService.updateEvent(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEvent(
			@RequestHeader("X-User-Role") String role, 
			@PathVariable Long id) {

		validateAdmin(role);
		eventService.deleteEvent(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping
	public ResponseEntity<List<SimpleEventResponseDTO>> getAllEvents() {
		return ResponseEntity.ok(eventService.getAllEvents());
	}

	@GetMapping("/city/{city}")
	public ResponseEntity<List<SimpleEventResponseDTO>> getAllEventsByCity(@PathVariable String city) {
		return ResponseEntity.ok(eventService.getEventsByCity(city));
	}

	@GetMapping("/search")
	public ResponseEntity<Page<SimpleEventResponseDTO>> searchEvents(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size, @RequestParam(defaultValue = "asc") String sort,
			@RequestParam(required = false) String city, @RequestParam(required = false) String venue) {
		return ResponseEntity.ok(eventService.searchEvents(page, size, sort, city, venue));
	}

	@GetMapping("/{eventId}/price")
	public ResponseEntity<ZonePriceResponseDTO> getZonePrice(@PathVariable Long eventId, @RequestParam Long zoneId) {

		return ResponseEntity.ok(eventService.getZonePrice(eventId, zoneId));
	}

	@GetMapping("/{eventId}/end-time")
	public LocalDateTime getEventEndTime(@PathVariable Long eventId) {
		return eventService.getEventEndTime(eventId);
	}

	@PostMapping("/reserve")
	public SeatReserveResponseDTO reserveSeats(@Valid @RequestBody SeatReserveRequestDTO dto) {

		return eventService.reserveSeats(dto);
	}

	@PutMapping("/release")
	public SeatReleaseResponseDTO releaseSeats(@Valid @RequestBody SeatReleaseRequestDTO dto) {

		return eventService.releaseSeats(dto);
	}

	private void validateAdmin(String role) {
		if (!"ADMIN".equalsIgnoreCase(role)) {
			throw new BusinessException("ADMIN role required");
		}
	}
}
