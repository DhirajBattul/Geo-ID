package com.practice.zipId.service;

import java.util.UUID;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.zipId.dto.AddressResponse;
import com.practice.zipId.model.UserAddress;
import com.practice.zipId.repo.ZipRepo;

@Service
public class ZipService {
	
	@Autowired
	ZipRepo repo; 

	public UserAddress createZipId(UserAddress address) {
		// TODO Auto-generated method stub
		
		String newZipId=generateUniqueZipId();
		
		address.setZipId(newZipId);
		 
		 return repo.save(address) ;
		 
		 
	}
	private String generateUniqueZipId() {
        String code;
        do {
           
            code = "ZIP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (repo.existsByZipId(code)); 
        
        return code;
    }
	public UserAddress getAddressById(String zipId) {
		
		return repo.findByZipId(zipId);
	}
	
	
}
