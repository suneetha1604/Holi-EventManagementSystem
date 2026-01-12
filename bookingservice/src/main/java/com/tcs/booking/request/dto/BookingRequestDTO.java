package com.tcs.booking.request.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequestDTO {
	
    @NotNull(message = "Event ID is required")
    private Long eventId;

    @NotNull(message = "Zone ID is required")
    private Long zoneId;

    @Min(value = 1, message = "Minimum 1 ticket required")
    private Integer tickets;

	public BookingRequestDTO() {
		
	}

	public BookingRequestDTO(@NotNull Long eventId, @NotNull Long zoneId, @Min(1) Integer tickets) {
		super();
		this.eventId = eventId;
		this.zoneId = zoneId;
		this.tickets = tickets;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public Long getZoneId() {
		return zoneId;
	}

	public void setZoneId(Long zoneId) {
		this.zoneId = zoneId;
	}

	public Integer getTickets() {
		return tickets;
	}

	public void setTickets(Integer tickets) {
		this.tickets = tickets;
	}

	@Override
	public String toString() {
		return "BookingRequestDTO [eventId=" + eventId + ", zoneId=" + zoneId + ", tickets=" + tickets + "]";
	}
    
    
}
