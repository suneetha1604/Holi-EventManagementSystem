package com.tcs.booking.clients;

import java.time.LocalDateTime;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.tcs.booking.request.dto.SeatReleaseRequestDTO;
import com.tcs.booking.request.dto.SeatReserveRequestDTO;
import com.tcs.booking.response.dto.SeatReserveResponseDTO;
import com.tcs.booking.response.dto.ZonePriceResponseDTO;
import com.tcs.booking.response.dto.SeatReleaseResponseDTO;

@FeignClient(name = "EVENTSERVICE")
public interface EventClient {

    @GetMapping("/api/events/{eventId}/price")
    public ResponseEntity<ZonePriceResponseDTO> getZonePrice(
            @PathVariable Long eventId,
            @RequestParam Long zoneId);

    // Reserve seats when booking
    @PostMapping("/api/events/reserve")
   public  SeatReserveResponseDTO reserveSeats(
            @RequestBody SeatReserveRequestDTO dto
    );

    // Release seats when cancel booking
    @PutMapping("/api/events/release")
    public SeatReleaseResponseDTO releaseSeats(
            @RequestBody SeatReleaseRequestDTO dto
    );
    
    @GetMapping("/api/events/{eventId}/end-time")
    public  LocalDateTime getEventEndTime(@PathVariable Long eventId);
}
