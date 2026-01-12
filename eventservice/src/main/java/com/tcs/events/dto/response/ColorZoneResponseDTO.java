package com.tcs.events.dto.response;

public class ColorZoneResponseDTO {
	private Long id;
	private String zoneName;
	private Integer capacity;
	private Integer remainingCapacity;
	private Double price;
	private Long eventId;

	public ColorZoneResponseDTO(Long id, String zoneName, Integer capacity, Integer remainingCapacity, Long eventId) {
		super();
		this.id = id;
		this.zoneName = zoneName;
		this.capacity = capacity;
		this.remainingCapacity = remainingCapacity;
		this.eventId = eventId;
	}

	public ColorZoneResponseDTO(Long id, String zoneName, Integer capacity, Integer remainingCapacity, Double price,
			Long eventId) {
		super();
		this.id = id;
		this.zoneName = zoneName;
		this.capacity = capacity;
		this.remainingCapacity = remainingCapacity;
		this.price = price;
		this.eventId = eventId;
	}

	public ColorZoneResponseDTO() {

	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Integer getRemainingCapacity() {
		return remainingCapacity;
	}

	public void setRemainingCapacity(Integer remainingCapacity) {
		this.remainingCapacity = remainingCapacity;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "ColorZoneResponseDTO [id=" + id + ", zoneName=" + zoneName + ", capacity=" + capacity
				+ ", remainingCapacity=" + remainingCapacity + ", price=" + price + ", eventId=" + eventId + "]";
	}

}
