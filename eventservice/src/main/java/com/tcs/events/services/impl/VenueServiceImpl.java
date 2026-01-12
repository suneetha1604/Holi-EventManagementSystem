package com.tcs.events.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.tcs.events.dto.request.VenueRequestDTO;
import com.tcs.events.dto.response.VenueResponseDTO;
import com.tcs.events.entities.Venue;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.exceptions.ResourceNotFoundException;
import com.tcs.events.mappers.VenueMapper;
import com.tcs.events.repositories.VenueRepository;
import com.tcs.events.services.VenueService;

@Service
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    public VenueServiceImpl(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }
    
    //----------------------CREATE VENUE---------------------------------//
    
    
    
	@Override
	public VenueResponseDTO createVenue(VenueRequestDTO dto) {
		 // 1. Duplicate validation
        if (venueRepository.existsByNameAndCity(dto.getName(), dto.getCity())) {
            throw new BusinessException("Venue already exists in this city");
        }

        // 2. DTO -> Entity
        Venue venue = VenueMapper.toEntity(dto);

        // 3. Save
        Venue savedVenue = venueRepository.save(venue);

        // 4. Entity -> Response DTO
        return VenueMapper.toResponse(savedVenue);
	}

	
	//-----------GET VENUES BY CITY--------------------//
	
	
	
	
	@Override
	public List<VenueResponseDTO> getVenuesByCity(String city) {
		  return venueRepository.findByCityIgnoreCase(city)
	                .stream()
	                .map(VenueMapper::toResponse)
	                .collect(Collectors.toList());
	}

	//-----------------------------UPDATE VENUE------------------------------//
	
	
	
	
	@Override
	public VenueResponseDTO updateVenue(Long venueId, VenueRequestDTO dto) {

        Venue existingVenue = venueRepository.findById(venueId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Venue not found with id: " + venueId));

        // Check duplicate if name or city changed
        boolean duplicateExists = venueRepository
                .existsByNameAndCity(dto.getName(), dto.getCity());

        if (duplicateExists &&
                !(existingVenue.getName().equalsIgnoreCase(dto.getName())
                        && existingVenue.getCity().equalsIgnoreCase(dto.getCity()))) {
            throw new BusinessException("Another venue already exists with same name and city");
        }

        existingVenue.setName(dto.getName());
        existingVenue.setCity(dto.getCity());
        existingVenue.setAddress(dto.getAddress());
        existingVenue.setCapacity(dto.getCapacity());

        Venue updatedVenue = venueRepository.save(existingVenue);
        return VenueMapper.toResponse(updatedVenue);
	}

	//----------------------DELETE VENUE--------------------------------//
	
	
	
	
	@Override
	public void deleteVenue(Long venueId) {
        Venue venue = venueRepository.findById(venueId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Venue not found with id: " + venueId));
        if (!venue.getEvents().isEmpty()) {
            throw new BusinessException(
                "Cannot delete venue. Events exist for this venue.");
        }

        venueRepository.delete(venue);
		
	}

	//-------------------------GET ALL VENUES---------------------------//
	
	
	
	@Override
	public List<VenueResponseDTO> getAllVenues() {
        return venueRepository.findAll()
                .stream()
                .map(VenueMapper::toResponse)
                .collect(Collectors.toList());
	}

}
