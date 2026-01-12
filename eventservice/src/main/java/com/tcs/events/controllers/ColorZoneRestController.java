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

import com.tcs.events.dto.request.ColorZoneRequestDTO;
import com.tcs.events.dto.response.ColorZoneResponseDTO;
import com.tcs.events.exceptions.BusinessException;
import com.tcs.events.services.ColorZoneService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/zones")
public class ColorZoneRestController {

    public ColorZoneRestController(ColorZoneService zoneService) {
		super();
		this.zoneService = zoneService;
	}

	private final ColorZoneService zoneService;

    @PostMapping
    public ResponseEntity<ColorZoneResponseDTO> createZone(
            @Valid @RequestBody ColorZoneRequestDTO dto,
            @RequestHeader("X-User-Role") String role) {
    	
    	validateAdmin(role);
    	
        return new ResponseEntity<>(zoneService.createZone(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColorZoneResponseDTO> updateZone(
            @PathVariable Long id,
            @Valid @RequestBody ColorZoneRequestDTO dto,
            @RequestHeader("X-User-Role") String role) {
    	
    	validateAdmin(role);
    	
        return ResponseEntity.ok(zoneService.updateZone(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteZone(@PathVariable Long id,
    		@RequestHeader("X-User-Role") String role) {
    	
    	validateAdmin(role);
    	
    	
        zoneService.deleteZone(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<ColorZoneResponseDTO>> getZonesByEvent(
            @PathVariable Long eventId) {
        return ResponseEntity.ok(zoneService.getZonesByEvent(eventId));
    }
    
    private void validateAdmin(String role) {
		if (!"ADMIN".equalsIgnoreCase(role)) {
			throw new BusinessException("ADMIN role required");
		}
	}
}
