package com.tcs.events.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "schedule_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduleItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String activityTitle;
	private LocalTime startTime;
	private LocalTime endTime;

	// Many schedule items belong to one event
	@ManyToOne
	@JoinColumn(name = "event_id")
	@JsonBackReference
	private Event event;

	
	
	public ScheduleItem() {
		super();

	}

	public ScheduleItem(Long id, String activityTitle, LocalTime startTime, LocalTime endTime, Event event) {
		super();
		this.id = id;
		this.activityTitle = activityTitle;
		this.startTime = startTime;
		this.endTime = endTime;
		this.event = event;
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

	public Event getEvent() {
		return event;
	}

	public void setEvent(Event event) {
		this.event = event;
	}

	@Override
	public String toString() {
		return "ScheduleItem [id=" + id + ", activityTitle=" + activityTitle + ", startTime=" + startTime + ", endTime="
				+ endTime + ", event=" + event + "]";
	}

}
