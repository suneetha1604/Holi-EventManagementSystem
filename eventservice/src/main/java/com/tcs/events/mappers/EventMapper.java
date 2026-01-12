package com.tcs.events.mappers;

import java.util.List;

import com.tcs.events.dto.request.EventRequestDTO;
import com.tcs.events.dto.response.ColorZoneResponseDTO;
import com.tcs.events.dto.response.EventResponseDTO;
import com.tcs.events.dto.response.ScheduleItemResponseDTO;
import com.tcs.events.dto.response.SimpleEventResponseDTO;
import com.tcs.events.entities.Event;

public class EventMapper {
	public static Event toEntity(EventRequestDTO request) {
        Event event = new Event();
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setTotalCapacity(request.getTotalCapacity());
        event.setRemainingCapacity(request.getTotalCapacity());
        return event;
    }

    public static EventResponseDTO toResponse(Event event,
                                           List<ColorZoneResponseDTO> zones,
                                           List<ScheduleItemResponseDTO> schedules) {

        EventResponseDTO response = new EventResponseDTO();
        response.setId(event.getId());
        response.setTitle(event.getTitle());
        response.setDescription(event.getDescription());
        response.setStartTime(event.getStartTime());
        response.setEndTime(event.getEndTime());
        response.setTotalCapacity(event.getTotalCapacity());
        response.setRemainingCapacity(event.getRemainingCapacity());

        response.setVenueId(event.getVenue().getId());
        response.setVenueName(event.getVenue().getName());
        response.setCity(event.getVenue().getCity());

        response.setZones(zones);
        response.setSchedules(schedules);

        return response;
    }

    public static SimpleEventResponseDTO toSimpleResponse(Event event) {
        SimpleEventResponseDTO response = new SimpleEventResponseDTO();
        response.setId(event.getId());
        response.setTitle(event.getTitle());
        response.setStartTime(event.getStartTime());
        response.setEndTime(event.getEndTime());
        response.setVenueName(event.getVenue().getName());
        response.setCity(event.getVenue().getCity());
        response.setRemainingCapacity(event.getRemainingCapacity());
        return response;
    }
}
