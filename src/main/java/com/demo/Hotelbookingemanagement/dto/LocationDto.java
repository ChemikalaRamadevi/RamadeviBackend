package com.demo.Hotelbookingemanagement.dto;
 
import lombok.Data;
 

public class LocationDto {
    private Long id;
    private String city;
    private String state;
    private String country;
    private String zipCode;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	public String getZipCode() {
		return zipCode;
	}
	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}
	public LocationDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LocationDto(Long id, String city, String state, String country, String zipCode) {
		super();
		this.id = id;
		this.city = city;
		this.state = state;
		this.country = country;
		this.zipCode = zipCode;
	}
	
}
 