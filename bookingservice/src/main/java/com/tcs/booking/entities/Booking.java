package com.tcs.booking.entities;

import java.time.LocalDateTime;

import com.tcs.booking.enums.BookingStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String userEmail;
    
    @Column(nullable = false)
    private Long eventId;
    
    @Column(nullable = false)
    private Long zoneId;
    
    @Column(nullable = false)
    private Integer tickets;

    @Column(nullable = false)
	private Double pricePerTicket;
    
    @Column(nullable = false)
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private LocalDateTime createdAt;
    

    public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Booking(Long id, Long eventId, Long zoneId, Integer tickets, Double pricePerTicket, Double totalAmount,
			BookingStatus status, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.eventId = eventId;
		this.zoneId = zoneId;
		this.tickets = tickets;
		this.pricePerTicket = pricePerTicket;
		this.totalAmount = totalAmount;
		this.status = status;
		this.createdAt = createdAt;
	}


	public Booking(Long id, Long userId, String userEmail, Long eventId, Long zoneId, Integer tickets,
			Double pricePerTicket, Double totalAmount, BookingStatus status, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.userEmail = userEmail;
		this.eventId = eventId;
		this.zoneId = zoneId;
		this.tickets = tickets;
		this.pricePerTicket = pricePerTicket;
		this.totalAmount = totalAmount;
		this.status = status;
		this.createdAt = createdAt;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Long getEventId() {
		return eventId;
	}


	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}


	public Long getZoneId() {
		return zoneId;
	}


	public void setZoneId(Long zoneId) {
		this.zoneId = zoneId;
	}


	public Integer getTickets() {
		return tickets;
	}


	public void setTickets(Integer tickets) {
		this.tickets = tickets;
	}


	public Double getPricePerTicket() {
		return pricePerTicket;
	}


	public void setPricePerTicket(Double pricePerTicket) {
		this.pricePerTicket = pricePerTicket;
	}


	public Double getTotalAmount() {
		return totalAmount;
	}


	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}


	public BookingStatus getStatus() {
		return status;
	}


	public void setStatus(BookingStatus status) {
		this.status = status;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	public String getUserEmail() {
		return userEmail;
	}


	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}


	@Override
	public String toString() {
		return "Booking [id=" + id + ", userId=" + userId + ", userEmail=" + userEmail + ", eventId=" + eventId
				+ ", zoneId=" + zoneId + ", tickets=" + tickets + ", pricePerTicket=" + pricePerTicket
				+ ", totalAmount=" + totalAmount + ", status=" + status + ", createdAt=" + createdAt + "]";
	}

    
}
