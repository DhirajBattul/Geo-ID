package com.practice.zipId.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.practice.zipId.dto.AddressResponse;
import com.practice.zipId.model.UserAddress;
import com.practice.zipId.service.ZipService;

@RestController
public class AddressController {
	
	@Autowired
	ZipService service;
	 
	
	 
	@PostMapping("create")
	public ResponseEntity<AddressResponse> createZipId(@RequestBody UserAddress address){
		UserAddress addressSaved= service.createZipId(address);
		return ResponseEntity.ok(new AddressResponse(addressSaved.getZipId()));
	}
	
	@GetMapping("address/{zipId}")
	public ResponseEntity<UserAddress> getAddressById(@PathVariable String zipId) {
		
		 
		return ResponseEntity.ok(service.getAddressById(zipId));
	}
	
	
	
}
