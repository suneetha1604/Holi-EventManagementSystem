package com.tcs.events.dto.response;

import java.time.LocalTime;

public class ScheduleItemResponseDTO {
	private Long id;
    private String activityTitle;
    private LocalTime startTime;
    private LocalTime endTime;

    private Long eventId;

	public ScheduleItemResponseDTO(Long id, String activityTitle, LocalTime startTime, LocalTime endTime,
			Long eventId) {
		super();
		this.id = id;
		this.activityTitle = activityTitle;
		this.startTime = startTime;
		this.endTime = endTime;
		this.eventId = eventId;
	}

	public ScheduleItemResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getActivityTitle() {
		return activityTitle;
	}

	public void setActivityTitle(String activityTitle) {
		this.activityTitle = activityTitle;
	}

	public LocalTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public LocalTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	@Override
	public String toString() {
		return "ScheduleItemResponseDTO [id=" + id + ", activityTitle=" + activityTitle + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", eventId=" + eventId + "]";
	}
}
