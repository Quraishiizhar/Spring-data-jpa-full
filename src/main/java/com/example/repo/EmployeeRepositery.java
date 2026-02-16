package com.example.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Employee;

@Repository
public interface EmployeeRepositery extends CrudRepository<Employee, Integer>{
	
	public Employee findByFirstName(String firstName);
	
	public List<Employee> findByFirstNameAndCity(String firstname,String city);
	
	public List<Employee> findBySalaryGreaterThanEqual(double salary);
	
	public List<Employee> findByFirstNameBetween(String start,String end);
	
	public List<Employee> findByFirstNameIn(List<String> names);
	
	public List<Employee> findByFirstNameAllIgnoreCase(String firstName);
	
	public List<Employee> findByFirstNameContaining(String firstName);
	
	public List<Employee> findByFirstNameContains(String firstName);
	
	public List<Employee> findByFirstNameEndingWith(String firstName);
	
	
	
	
	
	

}
