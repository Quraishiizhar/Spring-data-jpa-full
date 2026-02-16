package com.example.service;

import java.util.List;

import com.example.entity.Employee;

public interface EmployeeService {
	
	public Employee saveEmployee(Employee employee);
	
	public Employee getByfirstName(String firstName);
	
	public List<Employee> getFirstnameAndCity(String firstname,String city);
	
	public List<Employee> getSalaryGreterThan(double salary);
	
	public List<Employee> getFirstNameBetween(String start,String end);
	
	public List<Employee> getFirstNameByIn(List<String> firstName);
	
	public List<Employee> getFirstNameByIgnoreCase(String firstName);
	
	public List<Employee> getFirstNameByUsingConataing(String firstName);
	
	public List<Employee> getFirstNameByContains(String firstName);
	
	public List<Employee> getByFirstNameEndingWith(String firstName);

}
