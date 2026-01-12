package com.tcs.events.dto.request;

import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ScheduleItemRequestDTO {

	@NotBlank(message = "Activity title is required")
	private String activityTitle;

	@NotNull(message = "Start time is required")
	private LocalTime startTime;

	@NotNull(message = "End time is required")
	private LocalTime endTime;

	@NotNull(message = "Event id is required")
	private Long eventId;

	public ScheduleItemRequestDTO(@NotBlank(message = "Activity title is required") String activityTitle,
			@NotNull(message = "Start time is required") LocalTime startTime,
			@NotNull(message = "End time is required") LocalTime endTime,
			@NotNull(message = "Event id is required") Long eventId) {
		super();
		this.activityTitle = activityTitle;
		this.startTime = startTime;
		this.endTime = endTime;
		this.eventId = eventId;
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
		return "ScheduleItemRequestDTO [activityTitle=" + activityTitle + ", startTime=" + startTime + ", endTime="
				+ endTime + ", eventId=" + eventId + "]";
	}
}
