package com.tcs.events.services;

import java.util.List;

import com.tcs.events.dto.request.ColorZoneRequestDTO;
import com.tcs.events.dto.response.ColorZoneResponseDTO;

public interface ColorZoneService {
	ColorZoneResponseDTO createZone(ColorZoneRequestDTO dto);

	List<ColorZoneResponseDTO> getZonesByEvent(Long eventId);
  

    ColorZoneResponseDTO updateZone(Long zoneId, ColorZoneRequestDTO dto);

    void deleteZone(Long zoneId);

}
