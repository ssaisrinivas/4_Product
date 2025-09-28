package com.sai.springboot.ecom.dto;

public class AddressRequest {

	private String street;
	private String city;
	private String state;
	private String country;
	private String zipcode;
	public AddressRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public AddressRequest(String street, String city, String state, String country, String zipcode) {
		super();
		this.street = street;
		this.city = city;
		this.state = state;
		this.country = country;
		this.zipcode = zipcode;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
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
	public String getZipcode() {
		return zipcode;
	}
	public void setZipcode(String zipcode) {
		this.zipcode = zipcode;
	}
	@Override
	public String toString() {
		return "AddressRequestDTO [street=" + street + ", city=" + city + ", state=" + state + ", country=" + country
				+ ", zipcode=" + zipcode + "]";
	}

	
}
