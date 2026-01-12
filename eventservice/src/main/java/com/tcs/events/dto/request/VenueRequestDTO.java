package com.tcs.events.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VenueRequestDTO {

	@NotBlank(message = "Venue name is required")
    private String name;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;

	public VenueRequestDTO(@NotBlank(message = "Venue name is required") String name,
			@NotBlank(message = "City is required") String city,
			@NotBlank(message = "Address is required") String address,
			@NotNull(message = "Capacity is required") @Min(value = 1, message = "Capacity must be at least 1") Integer capacity) {
		super();
		this.name = name;
		this.city = city;
		this.address = address;
		this.capacity = capacity;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	@Override
	public String toString() {
		return "VenueRequestDTO [name=" + name + ", city=" + city + ", address=" + address + ", capacity=" + capacity
				+ "]";
	}
	
}
