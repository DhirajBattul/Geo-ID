package com.practice.zipId.dto;

public record GetAddressResponse(
		 String zipId,
		 String name,
		 String address,
		 String city,
	     String state,
	     String pincode) {

}
