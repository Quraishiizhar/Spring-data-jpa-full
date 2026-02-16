package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Product;
import com.example.service.ProductServiceImpl;

@RestController
@RequestMapping("/product")
public class ProductControllerForJpaPaginaAndSorting {
	
	@Autowired
	private ProductServiceImpl productServiceImpl;
	
	@PostMapping("/save")
	public Product savedproduct(@RequestBody Product product) {
		Product saveAllProduct = productServiceImpl.saveAllProduct(product);
		return saveAllProduct;
	}
	
	@GetMapping("/sorting")
	public List<Product> getAllSortingByAscSingleField(){
		List<Product> allBySorting = productServiceImpl.getAllBySorting();
		return allBySorting;
	}
	
	@GetMapping("/desc-sorting")
	public List<Product> getAllEmployeesSortedBySalaryWithDesc(){
		List<Product> allEmployeesSortedBySalaryDesc = productServiceImpl.getAllEmployeesSortedBySalaryDesc();
		return allEmployeesSortedBySalaryDesc;
	}
	
	@GetMapping("/desc-tow-fields")
	public List<Product> getAllEmployeesSortedByFirstNameAndWithSalary(){
		List<Product> allEmployeesSortedByFirstNameAndSalary = productServiceImpl.getAllEmployeesSortedByFirstNameAndSalary();
		return allEmployeesSortedByFirstNameAndSalary;
	}
	
	
	
	

}
