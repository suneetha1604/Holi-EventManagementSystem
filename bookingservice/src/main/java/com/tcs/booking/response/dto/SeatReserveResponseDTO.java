package com.tcs.booking.response.dto;

public class SeatReserveResponseDTO {
	private Double pricePerTicket;
	private String eventTitle;
	private String zoneName;
	public SeatReserveResponseDTO() {
		
	}
	public SeatReserveResponseDTO(Double pricePerTicket, String eventTitle, String zoneName) {
		super();
		this.pricePerTicket = pricePerTicket;
		this.eventTitle = eventTitle;
		this.zoneName = zoneName;
	}
	public Double getPricePerTicket() {
		return pricePerTicket;
	}
	public void setPricePerTicket(Double pricePerTicket) {
		this.pricePerTicket = pricePerTicket;
	}
	public String getEventTitle() {
		return eventTitle;
	}
	public void setEventTitle(String eventTitle) {
		this.eventTitle = eventTitle;
	}
	public String getZoneName() {
		return zoneName;
	}
	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}
	@Override
	public String toString() {
		return "SeatReserveResponseDTO [pricePerTicket=" + pricePerTicket + ", eventTitle=" + eventTitle + ", zoneName="
				+ zoneName + "]";
	}
}
