package com.tcs.events.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "color_zones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ColorZone {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String zoneName;
	private Integer capacity;
	private Integer remainingCapacity;
	@Column(nullable = false)
	private Double price;
	
	// Many zones belong to one event
	@ManyToOne
	@JoinColumn(name = "event_id")
	@JsonBackReference
	private Event event;

	@Version
	private Long version;


	public ColorZone(Long id, String zoneName, Integer capacity, Integer remainingCapacity, Event event, Long version) {
		super();
		this.id = id;
		this.zoneName = zoneName;
		this.capacity = capacity;
		this.remainingCapacity = remainingCapacity;
		this.event = event;
		this.version = version;
	}

	public ColorZone(Long id, String zoneName, Integer capacity, Integer remainingCapacity, Double price, Event event,
			Long version) {
		super();
		this.id = id;
		this.zoneName = zoneName;
		this.capacity = capacity;
		this.remainingCapacity = remainingCapacity;
		this.price = price;
		this.event = event;
		this.version = version;
	}

	public ColorZone() {
		super();
		// TODO Auto-generated constructor stub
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

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Event getEvent() {
		return event;
	}

	public void setEvent(Event event) {
		this.event = event;
	}

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

	@Override
	public String toString() {
		return "ColorZone [id=" + id + ", zoneName=" + zoneName + ", capacity=" + capacity + ", remainingCapacity="
				+ remainingCapacity + ", price=" + price + ", event=" + event + ", version=" + version + "]";
	}


}
