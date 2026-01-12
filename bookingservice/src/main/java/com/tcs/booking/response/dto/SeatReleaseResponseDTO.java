package com.tcs.booking.response.dto;

public class SeatReleaseResponseDTO {
	private String message;
    private Integer eventRemainingCapacity;
    private Integer zoneRemainingCapacity;
	public SeatReleaseResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SeatReleaseResponseDTO(String message, Integer eventRemainingCapacity, Integer zoneRemainingCapacity) {
		super();
		this.message = message;
		this.eventRemainingCapacity = eventRemainingCapacity;
		this.zoneRemainingCapacity = zoneRemainingCapacity;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Integer getEventRemainingCapacity() {
		return eventRemainingCapacity;
	}
	public void setEventRemainingCapacity(Integer eventRemainingCapacity) {
		this.eventRemainingCapacity = eventRemainingCapacity;
	}
	public Integer getZoneRemainingCapacity() {
		return zoneRemainingCapacity;
	}
	public void setZoneRemainingCapacity(Integer zoneRemainingCapacity) {
		this.zoneRemainingCapacity = zoneRemainingCapacity;
	}
	@Override
	public String toString() {
		return "SeatReleaseResponseDTO [message=" + message + ", eventRemainingCapacity=" + eventRemainingCapacity
				+ ", zoneRemainingCapacity=" + zoneRemainingCapacity + "]";
	}
}
