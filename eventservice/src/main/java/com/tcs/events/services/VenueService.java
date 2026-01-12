package com.tcs.events.services;

import java.util.List;

import com.tcs.events.dto.request.VenueRequestDTO;
import com.tcs.events.dto.response.VenueResponseDTO;

public interface VenueService {
	VenueResponseDTO createVenue(VenueRequestDTO request);

	VenueResponseDTO updateVenue(Long venueId, VenueRequestDTO dto);

	void deleteVenue(Long venueId);

	List<VenueResponseDTO> getVenuesByCity(String city);

    List<VenueResponseDTO> getAllVenues();
}
