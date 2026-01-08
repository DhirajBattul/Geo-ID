package com.practice.zipId.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UserAddress {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "zipId", unique = true, nullable = false, updatable = false)
	private String zipId;
	
	private String name;
	private String address;
	
	private String city;
    private String state;
    private String pincode;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getZipId() {
		return zipId;
	}
	public void setZipId(String zipId) {
		this.zipId = zipId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public UserAddress(Integer id, String zipId, String name, String address, String city, String state,
			String pincode) {
		super();
		this.id = id;
		this.zipId = zipId;
		this.name = name;
		this.address = address;
		
		this.city = city;
		this.state = state;
		this.pincode = pincode;
	}
	public UserAddress() {
		super();
	}
	@Override
	public String toString() {
		return "UserAddress [id=" + id + ", zipId=" + zipId + ", name=" + name + ", address=" + address + ", city=" + city + ", state=" + state + ", pincode=" + pincode + "]";
	}
    
    
	
}
