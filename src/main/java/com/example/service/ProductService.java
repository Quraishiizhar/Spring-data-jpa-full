package com.example.service;

import java.util.List;

import com.example.entity.Product;

public interface ProductService {
	
	public List<Product> getAllBySorting();
		
	public Product saveAllProduct(Product product);
	
	public List<Product> getAllEmployeesSortedBySalaryDesc();
	
	public List<Product> getAllEmployeesSortedByFirstNameAndSalary();

}
