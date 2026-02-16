package com.example.service;

import org.springframework.data.domain.Page;

import com.example.entity.Address;

public interface AddressService {
	
	public Address saveAddres(Address address);
	
	public Page getEmployees(int page,int size);
	
	public Page getEmployeesPagin(int page,int size);
	
	public Page getEmployeesPaginationAndSorting(int page,int size);

}
