package com.work.AddressService.service;

import org.springframework.stereotype.Service;

import com.work.AddressService.entity.Address;
import com.work.AddressService.repository.AddressRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AddressService {

	private AddressRepository repo;

	public Address getByStudentId(Long studentId){
		return repo.findByStudentId(studentId);
	}

	public Address save(Address address){
		return repo.save(address);
	}
}