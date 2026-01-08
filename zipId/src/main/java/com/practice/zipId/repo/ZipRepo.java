package com.practice.zipId.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.zipId.model.UserAddress;

public interface ZipRepo extends JpaRepository<UserAddress,Integer>{

	UserAddress findByZipId(String zipId);

	boolean existsByZipId(String zipId);
	
}
