package com.tcs.events.dto.response;

public class VenueResponseDTO {
	private Long id;
	private String name;
	private String city;
	private String address;
	private Integer capacity;
	public VenueResponseDTO(Long id, String name, String city, String address, Integer capacity) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
		this.address = address;
		this.capacity = capacity;
	}
	
	public VenueResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Integer getCapacity() {
		return capacity;
	}
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	@Override
	public String toString() {
		return "VenueResponseDTO [id=" + id + ", name=" + name + ", city=" + city + ", address=" + address
				+ ", capacity=" + capacity + "]";
	}
	
}
