package com.tcs.events.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class EventResponseDTO {
	
	private Long id;
	private String title;
	private String description;

	private LocalDateTime startTime;
	private LocalDateTime endTime;

	private Integer totalCapacity;
	private Integer remainingCapacity;

	// Venue info (flattened for UI)
	private Long venueId;
	private String venueName;
	private String city;

	// Child collections
	private List<ColorZoneResponseDTO> zones;
	private List<ScheduleItemResponseDTO> schedules;
	
	
	public EventResponseDTO(Long id, String title, String description, LocalDateTime startTime, LocalDateTime endTime,
			Integer totalCapacity, Integer remainingCapacity, Long venueId, String venueName, String city,
			List<ColorZoneResponseDTO> zones, List<ScheduleItemResponseDTO> schedules) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.startTime = startTime;
		this.endTime = endTime;
		this.totalCapacity = totalCapacity;
		this.remainingCapacity = remainingCapacity;
		this.venueId = venueId;
		this.venueName = venueName;
		this.city = city;
		this.zones = zones;
		this.schedules = schedules;
	}
	
	public EventResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}
	public Integer getTotalCapacity() {
		return totalCapacity;
	}
	public void setTotalCapacity(Integer totalCapacity) {
		this.totalCapacity = totalCapacity;
	}
	public Integer getRemainingCapacity() {
		return remainingCapacity;
	}
	public void setRemainingCapacity(Integer remainingCapacity) {
		this.remainingCapacity = remainingCapacity;
	}
	public Long getVenueId() {
		return venueId;
	}
	public void setVenueId(Long venueId) {
		this.venueId = venueId;
	}
	public String getVenueName() {
		return venueName;
	}
	public void setVenueName(String venueName) {
		this.venueName = venueName;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public List<ColorZoneResponseDTO> getZones() {
		return zones;
	}
	public void setZones(List<ColorZoneResponseDTO> zones) {
		this.zones = zones;
	}
	public List<ScheduleItemResponseDTO> getSchedules() {
		return schedules;
	}
	public void setSchedules(List<ScheduleItemResponseDTO> schedules) {
		this.schedules = schedules;
	}
	@Override
	public String toString() {
		return "EventResponseDTO [id=" + id + ", title=" + title + ", description=" + description + ", startTime="
				+ startTime + ", endTime=" + endTime + ", totalCapacity=" + totalCapacity + ", remainingCapacity="
				+ remainingCapacity + ", venueId=" + venueId + ", venueName=" + venueName + ", city=" + city
				+ ", zones=" + zones + ", schedules=" + schedules + "]";
	}
	
}
