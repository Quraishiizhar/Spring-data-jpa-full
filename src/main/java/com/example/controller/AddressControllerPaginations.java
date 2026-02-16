package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Address;
import com.example.service.AddressServiceImpl;

@RestController
@RequestMapping("address")
public class AddressControllerPaginations {

	@Autowired
	private AddressServiceImpl addressServiceImpl;

	@PostMapping("/save")
	public Address savedAddress(@RequestBody Address address) {
		Address saveAddres = addressServiceImpl.saveAddres(address);
		return saveAddres;
	}

	@GetMapping("/pagination")
	public Page<Address> getEmployeesWithPagination(@RequestParam int page, @RequestParam int size) {
		Page employees = addressServiceImpl.getEmployees(page, size);
		return employees;
	}

	@GetMapping("/pagination-name")
	public Page<Address> getEmployeesPagination(@RequestParam int page, @RequestParam int size) {
		Page employeesPagin = addressServiceImpl.getEmployeesPagin(page, size);
		return employeesPagin;
	}

	@GetMapping("/pagination-sorting")
	public Page<Address> getEmployeesPaginationAndSortingWith(@RequestParam int page, @RequestParam int size) {
		Page employeesPaginationAndSorting = addressServiceImpl.getEmployeesPaginationAndSorting(page, size);
		return employeesPaginationAndSorting;
	}

}
