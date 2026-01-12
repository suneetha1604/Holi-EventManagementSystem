package com.tcs.events.dto.response;

import java.time.LocalDateTime;

public class SimpleEventResponseDTO {
	private Long id;
    private String title;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private String venueName;
    private String city;

    private Integer remainingCapacity;

	public SimpleEventResponseDTO(Long id, String title, LocalDateTime startTime, LocalDateTime endTime,
			String venueName, String city, Integer remainingCapacity) {
		super();
		this.id = id;
		this.title = title;
		this.startTime = startTime;
		this.endTime = endTime;
		this.venueName = venueName;
		this.city = city;
		this.remainingCapacity = remainingCapacity;
	}
	

	public SimpleEventResponseDTO() {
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

	public Integer getRemainingCapacity() {
		return remainingCapacity;
	}

	public void setRemainingCapacity(Integer remainingCapacity) {
		this.remainingCapacity = remainingCapacity;
	}

	@Override
	public String toString() {
		return "SimpleEventResponseDTO [id=" + id + ", title=" + title + ", startTime=" + startTime + ", endTime="
				+ endTime + ", venueName=" + venueName + ", city=" + city + ", remainingCapacity=" + remainingCapacity
				+ "]";
	}
    
}
