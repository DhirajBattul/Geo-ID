package com.practice.zipId.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.zipId.model.UserAddress;

public interface ZipRepo extends JpaRepository<UserAddress,Integer>{

	Optional<UserAddress> findByZipId(String zipId);

	boolean existsByZipId(String zipId);
	
}
