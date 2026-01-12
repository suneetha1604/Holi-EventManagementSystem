package com.tcs.events.mappers;

import com.tcs.events.dto.request.VenueRequestDTO;
import com.tcs.events.dto.response.VenueResponseDTO;
import com.tcs.events.entities.Venue;

public class VenueMapper {

	public static Venue toEntity(VenueRequestDTO request) {
		Venue venue = new Venue();
		venue.setName(request.getName());
		venue.setCity(request.getCity());
		venue.setAddress(request.getAddress());
		venue.setCapacity(request.getCapacity());
		return venue;
	}
	  public static VenueResponseDTO toResponse(Venue venue) {
	        VenueResponseDTO response = new VenueResponseDTO();
	        response.setId(venue.getId());
	        response.setName(venue.getName());
	        response.setCity(venue.getCity());
	        response.setAddress(venue.getAddress());
	        response.setCapacity(venue.getCapacity());
	        return response;
	    }
}
