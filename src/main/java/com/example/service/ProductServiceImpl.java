package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.entity.Product;
import com.example.repo.ProductRepositery;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepositery productRepositery;

	@Override
	public List<Product> getAllBySorting() {
		List<Product> list = productRepositery.findAll(Sort.by("name"));
		return list;
	}

	@Override
	public Product saveAllProduct(Product product) {
		Product product2 = productRepositery.save(product);
		return product2;
	}

	@Override
	public List<Product> getAllEmployeesSortedBySalaryDesc() {
		List<Product> list = productRepositery.findAll(Sort.by("name", "price"));
		return list;
	}

	@Override
	public List<Product> getAllEmployeesSortedByFirstNameAndSalary() {
		List<Product> list = productRepositery.findAll(Sort.by(Direction.DESC, "name", "quantity"));
		return list;
	}

}
