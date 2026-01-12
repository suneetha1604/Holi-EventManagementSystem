package com.tcs.events.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ColorZoneRequestDTO {

	@NotBlank(message = "Zone name is required")
    private String zoneName;

    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive")
    private Double price;


    @NotNull(message = "Event id is required")
    private Long eventId;

	public ColorZoneRequestDTO(@NotBlank(message = "Zone name is required") String zoneName,
			@NotNull(message = "Capacity is required") @Min(value = 1, message = "Capacity must be at least 1") Integer capacity,
			@NotNull(message = "Event id is required") Long eventId) {
		super();
		this.zoneName = zoneName;
		this.capacity = capacity;
		this.eventId = eventId;
	}

	public ColorZoneRequestDTO(@NotBlank(message = "Zone name is required") String zoneName,
			@NotNull(message = "Capacity is required") @Min(value = 1, message = "Capacity must be at least 1") Integer capacity,
			@NotNull(message = "Price is required") @DecimalMin(value = "0.0", inclusive = false, message = "Price must be positive") Double price,
			@NotNull(message = "Event id is required") Long eventId) {
		super();
		this.zoneName = zoneName;
		this.capacity = capacity;
		this.price = price;
		this.eventId = eventId;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	@Override
	public String toString() {
		return "ColorZoneRequestDTO [zoneName=" + zoneName + ", capacity=" + capacity + ", price=" + price
				+ ", eventId=" + eventId + "]";
	}
	
	
    
}
