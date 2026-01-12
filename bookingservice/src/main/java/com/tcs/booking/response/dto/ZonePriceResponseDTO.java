package com.tcs.booking.response.dto;

public class ZonePriceResponseDTO {
	 private Double pricePerTicket;

	 public ZonePriceResponseDTO() {
		
	 }

	 public ZonePriceResponseDTO(Double pricePerTicket) {
		super();
		this.pricePerTicket = pricePerTicket;
	 }

	 public Double getPricePerTicket() {
		 return pricePerTicket;
	 }

	 public void setPricePerTicket(Double pricePerTicket) {
		 this.pricePerTicket = pricePerTicket;
	 }

	 @Override
	 public String toString() {
		return "ZonePriceResponseDTO [pricePerTicket=" + pricePerTicket + "]";
	 }
	 
}
