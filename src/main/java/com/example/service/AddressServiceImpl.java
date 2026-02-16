package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.entity.Address;
import com.example.repo.AddressRepositery;

@Service
public class AddressServiceImpl implements AddressService {

	@Autowired
	private AddressRepositery addressRepositery;

	@Override
	public Address saveAddres(Address address) {
		Address address2 = addressRepositery.save(address);
		return address2;
	}

	@Override
	public Page getEmployees(int page, int size) {
		PageRequest pageRequest = PageRequest.of(page, size);
		Page<Address> page2 = addressRepositery.findAll(pageRequest);
		return page2;
	}

	@Override
	public Page getEmployeesPagin(int page, int size) {
		PageRequest pageRequest = PageRequest.of(page, size, Direction.DESC, "firstName");
		Page<Address> page2 = addressRepositery.findAll(pageRequest);
		return page2;
	}

	@Override
	public Page getEmployeesPaginationAndSorting(int page, int size) {
		PageRequest pageRequest = PageRequest.of(page, size, Sort.by("firstName"));
		Page<Address> page2 = addressRepositery.findAll(pageRequest);
		return page2;
	}

}
