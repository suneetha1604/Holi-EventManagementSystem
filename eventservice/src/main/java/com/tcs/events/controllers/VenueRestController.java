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

import com.tcs.events.dto.request.VenueRequestDTO;
import com.tcs.events.dto.response.VenueResponseDTO;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.services.VenueService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/venues")
public class VenueRestController {

    private final VenueService venueService;
    

    public VenueRestController(VenueService venueService) {
		super();
		this.venueService = venueService;
	}

	@PostMapping
    public ResponseEntity<VenueResponseDTO> createVenue(
    		
            @Valid @RequestBody VenueRequestDTO dto,@RequestHeader("X-User-Role") String role) {
		
		 validateAdmin(role);
        return new ResponseEntity<>(venueService.createVenue(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VenueResponseDTO> updateVenue(
    		@RequestHeader("X-User-Role") String role,
            @PathVariable Long id,
            @Valid @RequestBody VenueRequestDTO dto) {
    	
    	validateAdmin(role);
        return ResponseEntity.ok(venueService.updateVenue(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenue(
    		@PathVariable Long id,
    		@RequestHeader("X-User-Role") String role) {
    	validateAdmin(role);
        venueService.deleteVenue(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<VenueResponseDTO>> getAllVenues() {
        return ResponseEntity.ok(venueService.getAllVenues());
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<VenueResponseDTO>> getByCity(
            @PathVariable String city) {
        return ResponseEntity.ok(venueService.getVenuesByCity(city));
    }
    
    
    private void validateAdmin(String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new BusinessException("ADMIN role required");
        }
    }
}

