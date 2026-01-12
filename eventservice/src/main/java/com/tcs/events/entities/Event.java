package com.tcs.events.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;


@Entity
@Table(name = "events")
public class Event {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Integer totalCapacity;
    private Integer remainingCapacity;

    // Many events can happen at one venue
    @ManyToOne
    @JoinColumn(name = "venue_id")
    private Venue venue;

    // One event has many zones
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ColorZone> colorZones;

    // One event has many schedule items
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ScheduleItem> scheduleItems;

    public Event(Long id, String title, String description, LocalDateTime startTime, LocalDateTime endTime,
			Integer totalCapacity, Integer remainingCapacity, Venue venue, List<ColorZone> colorZones,
			List<ScheduleItem> scheduleItems, Long version) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.startTime = startTime;
		this.endTime = endTime;
		this.totalCapacity = totalCapacity;
		this.remainingCapacity = remainingCapacity;
		this.venue = venue;
		this.colorZones = colorZones;
		this.scheduleItems = scheduleItems;
		this.version = version;
	}


	public List<ColorZone> getColorZones() {
		return colorZones;
	}


	public void setColorZones(List<ColorZone> colorZones) {
		this.colorZones = colorZones;
	}


	public List<ScheduleItem> getScheduleItems() {
		return scheduleItems;
	}


	public void setScheduleItems(List<ScheduleItem> scheduleItems) {
		this.scheduleItems = scheduleItems;
	}

	// Optimistic locking (prevents overbooking)
    @Version
    private Long version;
    
    
    public Event(Long id, String title, String description, LocalDateTime startTime, LocalDateTime endTime,
			Integer totalCapacity, Integer remainingCapacity, Venue venue, Long version) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.startTime = startTime;
		this.endTime = endTime;
		this.totalCapacity = totalCapacity;
		this.remainingCapacity = remainingCapacity;
		this.venue = venue;
		this.version = version;
	}


	public Event() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "Event [id=" + id + ", title=" + title + ", description=" + description + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", totalCapacity=" + totalCapacity + ", remainingCapacity="
				+ remainingCapacity + ", venue=" + venue + ", colorZones=" + colorZones + ", scheduleItems="
				+ scheduleItems + ", version=" + version + "]";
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

	public Venue getVenue() {
		return venue;
	}

	
	public void setVenue(Venue venue) {
		this.venue = venue;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}
}
