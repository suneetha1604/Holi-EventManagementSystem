package com.tcs.events.mappers;

import com.tcs.events.dto.request.ColorZoneRequestDTO;
import com.tcs.events.dto.response.ColorZoneResponseDTO;
import com.tcs.events.entities.ColorZone;
import com.tcs.events.entities.Event;

public class ColorZoneMapper {
	

    public static ColorZone toEntity(ColorZoneRequestDTO request, Event event) {
        ColorZone zone = new ColorZone();
        zone.setZoneName(request.getZoneName());
        zone.setCapacity(request.getCapacity());
        zone.setRemainingCapacity(request.getCapacity());
        zone.setPrice(request.getPrice());
        zone.setEvent(event);
        return zone;
    }

    public static ColorZoneResponseDTO toResponse(ColorZone zone) {
        ColorZoneResponseDTO response = new ColorZoneResponseDTO();
        response.setId(zone.getId());
        response.setZoneName(zone.getZoneName());
        response.setCapacity(zone.getCapacity());
        response.setRemainingCapacity(zone.getRemainingCapacity());
        response.setPrice(zone.getPrice());
        response.setEventId(zone.getEvent().getId());
        return response;
    }
}
