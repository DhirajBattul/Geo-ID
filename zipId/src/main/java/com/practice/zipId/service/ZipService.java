package com.practice.zipId.service;

import java.util.UUID;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.practice.zipId.dto.AddressResponse;
import com.practice.zipId.dto.GetAddressResponse;
import com.practice.zipId.exception.AddressNotFoundException;
import com.practice.zipId.exception.ZipIDAlreadyExistsException;
import com.practice.zipId.model.UserAddress;
import com.practice.zipId.repo.ZipRepo;

@Service
public class ZipService {
	
	@Autowired
	ZipRepo repo; 

	public AddressResponse createZipId(UserAddress address) {
		// TODO Auto-generated method stub
		
		int maxRetries=3;
		
		for(int i=0;i<maxRetries;i++) {
			try {
				String code = "ZIP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	            address.setZipId(code);
	            
	            UserAddress saveAddress= repo.save(address) ;
	            return new AddressResponse(saveAddress.getZipId());
			}catch (DataIntegrityViolationException e) {
				System.out.println("Collision detected! Retrying...");
			}
		}
		throw new ZipIDAlreadyExistsException("failed to generate!!!");
		 
		 	 		 
	}
	
	
	
	
	
	public GetAddressResponse getAddressById(String zipId) {
		
		UserAddress getAddress= repo.findByZipId(zipId).orElseThrow(()-> new AddressNotFoundException("Address not found of id "+zipId));
		
		return new GetAddressResponse(getAddress.getZipId(),
									  getAddress.getName(),
									  getAddress.getAddress(),
									  getAddress.getCity(),
									  getAddress.getState(),
									  getAddress.getPincode()
										);
	}
	
	
}
