package com.tcs.events.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class SeatReserveRequestDTO {

	@NotNull(message = "Event ID is required")
    private Long eventId;

    @NotNull(message = "Zone ID is required")
    private Long zoneId;

    @Min(value = 1, message = "Tickets must be at least 1")
    private Integer tickets;

	public SeatReserveRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SeatReserveRequestDTO(@NotNull(message = "Event ID is required") Long eventId,
			@NotNull(message = "Zone ID is required") Long zoneId,
			@Min(value = 1, message = "Tickets must be at least 1") Integer tickets) {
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
		return "SeatReserveRequestDTO [eventId=" + eventId + ", zoneId=" + zoneId + ", tickets=" + tickets + "]";
	}
}
