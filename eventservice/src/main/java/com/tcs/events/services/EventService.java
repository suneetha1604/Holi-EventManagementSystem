package com.tcs.events.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;

import com.tcs.events.dto.request.EventRequestDTO;
import com.tcs.events.dto.request.SeatReleaseRequestDTO;
import com.tcs.events.dto.request.SeatReserveRequestDTO;
import com.tcs.events.dto.response.EventResponseDTO;
import com.tcs.events.dto.response.SeatReleaseResponseDTO;
import com.tcs.events.dto.response.SeatReserveResponseDTO;
import com.tcs.events.dto.response.SimpleEventResponseDTO;
import com.tcs.events.dto.response.ZonePriceResponseDTO;

public interface EventService {
    EventResponseDTO createEvent(EventRequestDTO dto);

    List<SimpleEventResponseDTO> getEventsByCity(String city);

    EventResponseDTO getEventDetails(Long eventId);

	EventResponseDTO updateEvent(Long eventId, EventRequestDTO dto);

	void deleteEvent(Long eventId);

	List<SimpleEventResponseDTO> getAllEvents();
	
	Page<SimpleEventResponseDTO> searchEvents(
	        int page,
	        int size,
	        String sort,
	        String city,
	        String venue
	);
	
	ZonePriceResponseDTO getZonePrice(Long eventId, Long zoneId);

	LocalDateTime getEventEndTime(Long eventId);
	SeatReserveResponseDTO reserveSeats(SeatReserveRequestDTO dto);

	SeatReleaseResponseDTO releaseSeats(SeatReleaseRequestDTO dto);


}
