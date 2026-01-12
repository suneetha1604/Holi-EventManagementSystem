package com.tcs.events.services.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.tcs.events.dto.request.EventRequestDTO;
import com.tcs.events.dto.request.SeatReleaseRequestDTO;
import com.tcs.events.dto.request.SeatReserveRequestDTO;
import com.tcs.events.dto.response.EventResponseDTO;
import com.tcs.events.dto.response.SeatReleaseResponseDTO;
import com.tcs.events.dto.response.SeatReserveResponseDTO;
import com.tcs.events.dto.response.SimpleEventResponseDTO;
import com.tcs.events.dto.response.ZonePriceResponseDTO;
import com.tcs.events.entities.ColorZone;
import com.tcs.events.entities.Event;
import com.tcs.events.entities.Venue;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.exceptions.ResourceNotFoundException;
import com.tcs.events.mappers.ColorZoneMapper;
import com.tcs.events.mappers.EventMapper;
import com.tcs.events.mappers.ScheduleItemMapper;
import com.tcs.events.repositories.ColorZoneRepository;
import com.tcs.events.repositories.EventRepository;
import com.tcs.events.repositories.VenueRepository;
import com.tcs.events.services.EventService;

import jakarta.transaction.Transactional;

@Service
public class EventServiceImpl implements EventService {
	private final EventRepository eventRepository;
	private final VenueRepository venueRepository;
	private final ColorZoneRepository colorZoneRepository;

	public EventServiceImpl(EventRepository eventRepository, VenueRepository venueRepository,ColorZoneRepository colorZoneRepository) {
		this.eventRepository = eventRepository;
		this.venueRepository = venueRepository;
		this.colorZoneRepository = colorZoneRepository;
	}

	//========================CREATE EVENT=================================//
	
	@Override
	public EventResponseDTO createEvent(EventRequestDTO dto) {
        //validating date and time 
		validateDateTime(dto);

		Venue venue = venueRepository.findById(dto.getVenueId())
				.orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
		
		//validating event capacity with venue capacity
		
		validateEventCapacity(dto.getTotalCapacity(), venue.getCapacity());

		if (eventRepository.existsByTitleAndVenueId(dto.getTitle(), dto.getVenueId())) {
			throw new BusinessException("Event already exists in this venue");
		}
		
		// validating the event with existing events time 
		 validateOverlappingEvent(null, venue.getId(),
	                dto.getStartTime(), dto.getEndTime());

		Event event = EventMapper.toEntity(dto);
		event.setVenue(venue);

		Event savedEvent = eventRepository.save(event);

		return EventMapper.toResponse(savedEvent, List.of(), List.of());

	}
	
	// -------------------------- UPDATE EVENT -----------------------------------------//
    @Override
    public EventResponseDTO updateEvent(Long eventId, EventRequestDTO dto) {

        validateDateTime(dto);

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new BusinessException("Event not found"));

        Venue venue = venueRepository.findById(dto.getVenueId())
                .orElseThrow(() -> new BusinessException("Venue not found"));

        validateEventCapacity(dto.getTotalCapacity(), venue.getCapacity());

        validateBookedSeats(event, dto.getTotalCapacity());

        validateZoneCapacity(event, dto.getTotalCapacity());

        validateOverlappingEvent(eventId, venue.getId(),
                dto.getStartTime(), dto.getEndTime());

        // update fields
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setStartTime(dto.getStartTime());
        event.setEndTime(dto.getEndTime());
        event.setTotalCapacity(dto.getTotalCapacity());

        int booked = event.getTotalCapacity() - event.getRemainingCapacity();
        event.setRemainingCapacity(dto.getTotalCapacity() - booked);

        event.setVenue(venue);

        Event updated = eventRepository.save(event);

        return EventMapper.toResponse(updated, List.of(), List.of());
    }

    
	@Override
	public List<SimpleEventResponseDTO> getEventsByCity(String city) {
		return eventRepository.findByVenueCityIgnoreCase(city).stream().map(EventMapper::toSimpleResponse)
				.collect(Collectors.toList());
	}
	
    // ---------------- GET ALL EVENTS ----------------//
    @Override
    public List<SimpleEventResponseDTO> getAllEvents() {

        return eventRepository.findAll()
                .stream()
                .map(EventMapper::toSimpleResponse)
                .collect(Collectors.toList());
    }
	
	//---------------DELETE EVENT BY ID------------------------//
	@Override
    public void deleteEvent(Long eventId) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new BusinessException("Event not found"));

        int booked = event.getTotalCapacity() - event.getRemainingCapacity();

        if (booked > 0) {
            throw new BusinessException("Cannot delete event with active bookings");
        }

        eventRepository.delete(event);
    }
	
	//-------------------GET EVENT BY ID----------------------//

	@Override
	public EventResponseDTO getEventDetails(Long eventId) {

		Event event = eventRepository.findById(eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found"));

		var zones = event.getColorZones().stream().map(ColorZoneMapper::toResponse).collect(Collectors.toList());

		var schedules = event.getScheduleItems().stream().map(ScheduleItemMapper::toResponse)
				.collect(Collectors.toList());

		return EventMapper.toResponse(event, zones, schedules);
	}

	@Override
	public LocalDateTime getEventEndTime(Long eventId) {
	    return eventRepository.findById(eventId)
	            .orElseThrow(() -> new ResourceNotFoundException("Event not found"))
	            .getEndTime();
	}
	
	
	// ------------------------------------------------------------------------------//
	// ------------------------------validations--------------------------------------//
	// ------------------------------------------------------------------------------//



	private void validateDateTime(EventRequestDTO dto) {
		if (dto.getStartTime().isAfter(dto.getEndTime())) {
			throw new BusinessException("Start time must be before end time");
		}
	}
	
    private void validateEventCapacity(Integer eventCapacity, Integer venueCapacity) {
        if (eventCapacity > venueCapacity) {
            throw new BusinessException(
                    "Event capacity cannot exceed venue capacity (" + venueCapacity + ")");
        }
    }
    
    private void validateOverlappingEvent(
            Long eventId,
            Long venueId,
            java.time.LocalDateTime start,
            java.time.LocalDateTime end) {

        boolean exists;

        if (eventId == null) {
            exists = eventRepository.existsOverlappingEvent(
                    venueId, start, end);
        } else {
            exists = eventRepository.existsOverlappingEventForUpdate(
                    venueId, eventId, start, end);
        }

        if (exists) {
            throw new BusinessException(
                    "Another event already exists in this venue during the selected time");
        }
    }
    
    private void validateZoneCapacity(Event event, Integer newCapacity) {
        int zonesCapacity = event.getColorZones()
                .stream()
                .mapToInt(z -> z.getCapacity())
                .sum();

        if (newCapacity < zonesCapacity) {
            throw new BusinessException(
                    "Event capacity cannot be less than total zone capacity (" + zonesCapacity + ")");
        }
    }
    private void validateBookedSeats(Event event, Integer newCapacity) {
        int booked = event.getTotalCapacity() - event.getRemainingCapacity();

        if (newCapacity < booked) {
            throw new BusinessException(
                    "Event capacity cannot be less than already booked seats (" + booked + ")");
        }
    }

    @Override
    public Page<SimpleEventResponseDTO> searchEvents(
            int page,
            int size,
            String sort,
            String city,
            String venue) {

        Sort sorting = sort.equalsIgnoreCase("desc")
                ? Sort.by("startTime").descending()
                : Sort.by("startTime").ascending();

        Pageable pageable = PageRequest.of(page, size, sorting);

        Page<Event> eventsPage =
                eventRepository.searchEvents(city, venue, pageable);

        return eventsPage.map(EventMapper::toSimpleResponse);
    }

	@Override
	public ZonePriceResponseDTO getZonePrice(Long eventId, Long zoneId) {
		 Event event = eventRepository.findById(eventId)
		            .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

		    ColorZone zone = event.getColorZones()
		            .stream()
		            .filter(z -> z.getId().equals(zoneId))
		            .findFirst()
		            .orElseThrow(() -> new ResourceNotFoundException("Zone not found"));
		    ZonePriceResponseDTO dto = new ZonePriceResponseDTO();
		    dto.setPricePerTicket(zone.getPrice());

		    return dto;
	}

	
	@Override
	@Transactional
	public SeatReserveResponseDTO reserveSeats(SeatReserveRequestDTO dto) {

	    Event event = eventRepository.findById(dto.getEventId())
	            .orElseThrow(() -> new BusinessException("Event not found"));

	    ColorZone zone = colorZoneRepository.findById(dto.getZoneId())
	            .orElseThrow(() -> new BusinessException("Zone not found"));

	    if (!zone.getEvent().getId().equals(event.getId())) {
	        throw new BusinessException("Zone does not belong to selected event");
	    }

	    if (zone.getRemainingCapacity() < dto.getTickets()) {
	        throw new BusinessException("Not enough seats available in zone");
	    }

	    if (event.getRemainingCapacity() < dto.getTickets()) {
	        throw new BusinessException("Not enough seats available in event");
	    }

	    // Deduct capacity
	    zone.setRemainingCapacity(
	            zone.getRemainingCapacity() - dto.getTickets());

	    event.setRemainingCapacity(
	            event.getRemainingCapacity() - dto.getTickets());

	    colorZoneRepository.save(zone);
	    eventRepository.save(event);

	    SeatReserveResponseDTO response = new SeatReserveResponseDTO();
	    response.setPricePerTicket(zone.getPrice());
	    response.setEventTitle(event.getTitle());
	    response.setZoneName(zone.getZoneName());

	    return response;
	}

	@Override
	@Transactional
	public SeatReleaseResponseDTO releaseSeats(SeatReleaseRequestDTO dto) {

	    Event event = eventRepository.findById(dto.getEventId())
	            .orElseThrow(() -> new BusinessException("Event not found"));

	    ColorZone zone = colorZoneRepository.findById(dto.getZoneId())
	            .orElseThrow(() -> new BusinessException("Zone not found"));

	    if (!zone.getEvent().getId().equals(event.getId())) {
	        throw new BusinessException("Zone does not belong to selected event");
	    }

	    int updatedZoneCapacity = zone.getRemainingCapacity() + dto.getTickets();
	    if (updatedZoneCapacity > zone.getCapacity()) {
	        throw new BusinessException("Zone capacity overflow detected");
	    }

	    int updatedEventCapacity = event.getRemainingCapacity() + dto.getTickets();
	    if (updatedEventCapacity > event.getTotalCapacity()) {
	        throw new BusinessException("Event capacity overflow detected");
	    }

	    zone.setRemainingCapacity(updatedZoneCapacity);
	    event.setRemainingCapacity(updatedEventCapacity);

	    colorZoneRepository.save(zone);
	    eventRepository.save(event);

	    SeatReleaseResponseDTO response = new SeatReleaseResponseDTO();
	    response.setMessage("Seats released successfully");
	    response.setZoneRemainingCapacity(zone.getRemainingCapacity());
	    response.setEventRemainingCapacity(event.getRemainingCapacity());

	    return response;
	}
	

}
