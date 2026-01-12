package com.tcs.booking.response.dto;

import java.time.LocalDateTime;

import com.tcs.booking.enums.BookingStatus;

public class BookingResponseDTO {
	private Long bookingId;
	private Long userId;
    private String userEmail;
	private Long eventId;
	private Long zoneId;
	private Integer tickets;

	private Double pricePerTicket;
	private Double totalAmount;

	private BookingStatus status;
	private LocalDateTime bookedAt;

	public BookingResponseDTO() {
		
	}



	public BookingResponseDTO(Long bookingId, Long userId, String userEmail, Long eventId, Long zoneId, Integer tickets,
			Double pricePerTicket, Double totalAmount, BookingStatus status, LocalDateTime bookedAt) {
		super();
		this.bookingId = bookingId;
		this.userId = userId;
		this.userEmail = userEmail;
		this.eventId = eventId;
		this.zoneId = zoneId;
		this.tickets = tickets;
		this.pricePerTicket = pricePerTicket;
		this.totalAmount = totalAmount;
		this.status = status;
		this.bookedAt = bookedAt;
	}



	public BookingResponseDTO(Long bookingId, Long eventId, Long zoneId, Integer tickets, Double pricePerTicket,
			Double totalAmount, BookingStatus status) {
		super();
		this.bookingId = bookingId;
		this.eventId = eventId;
		this.zoneId = zoneId;
		this.tickets = tickets;
		this.pricePerTicket = pricePerTicket;
		this.totalAmount = totalAmount;
		this.status = status;
	}

	public Long getBookingId() {
		return bookingId;
	}

	public void setBookingId(Long bookingId) {
		this.bookingId = bookingId;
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

	public LocalDateTime getBookedAt() {
		return bookedAt;
	}



	public void setBookedAt(LocalDateTime bookedAt) {
		this.bookedAt = bookedAt;
	}



	@Override
	public String toString() {
		return "BookingResponseDTO [bookingId=" + bookingId + ", userId=" + userId + ", userEmail=" + userEmail
				+ ", eventId=" + eventId + ", zoneId=" + zoneId + ", tickets=" + tickets + ", pricePerTicket="
				+ pricePerTicket + ", totalAmount=" + totalAmount + ", status=" + status + ", bookedAt=" + bookedAt
				+ "]";
	}
	
	
	
}
