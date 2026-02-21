package com.likith.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int addId;
	private String email;
	private String name;
	private String phoneNumber;
	private String building;
	private String address;
	private String city;
	private String pincode;
	private String landmark;
	
	
	public String getLandmark() {
		return landmark;
	}
	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}
	public int getAddId() {
		return addId;
	}
	public void setAddId(int addId) {
		this.addId = addId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getBuilding() {
		return building;
	}
	public void setBuilding(String building) {
		this.building = building;
	}
	
	public Address(String email, String name, String phoneNumber, String building, 
			String address, String city, String pincode,
			 String landmark) {
		super();
		this.email = email;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.city = city;
		this.pincode = pincode;
		this.building = building;
		this.landmark = landmark;
	}
	public Address() {
		
	}
	
	@Override
	public String toString() {
		return "AddressEntity [addressId=" + addId + ", email=" + email + ", name=" + name + ", phoneNumber=" + phoneNumber
				+ ", address=" + address + ", city=" + city + ", pincode=" + pincode + ", building=" + building + "Landmark"+landmark+ "]";
	}
}
