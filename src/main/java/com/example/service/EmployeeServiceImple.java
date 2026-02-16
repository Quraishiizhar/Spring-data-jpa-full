package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.repo.EmployeeRepositery;

@Service
public class EmployeeServiceImple implements EmployeeService {

	@Autowired
	private EmployeeRepositery employeeRepositery;

	@Override
	public Employee saveEmployee(Employee employee) {
		Employee employee2 = employeeRepositery.save(employee);
		return employee2;
	}

	@Override
	public Employee getByfirstName(String firstName) {
		Employee byFirstName = employeeRepositery.findByFirstName(firstName);
		return byFirstName;
	}

	@Override
	public List<Employee> getFirstnameAndCity(String firstname, String city) {
		List<Employee> byFirstNameAndCity = employeeRepositery.findByFirstNameAndCity(firstname, city);
		return byFirstNameAndCity;
	}

	@Override
	public List<Employee> getSalaryGreterThan(double salary) {
		List<Employee> bySalaryGreaterThanEqual = employeeRepositery.findBySalaryGreaterThanEqual(salary);
		return bySalaryGreaterThanEqual;
	}

	@Override
	public List<Employee> getFirstNameBetween(String start,String end) {
		List<Employee> byFirstNameBetween = employeeRepositery.findByFirstNameBetween(start,end);
		return byFirstNameBetween;
	}

	@Override
	public List<Employee> getFirstNameByIn(List<String> firstName) {
		List<Employee> byFirstNameIn = employeeRepositery.findByFirstNameIn(firstName);
		return byFirstNameIn;
	}

	@Override
	public List<Employee> getFirstNameByIgnoreCase(String firstName) {
		List<Employee> byFirstNameAllIgnoreCase = employeeRepositery.findByFirstNameAllIgnoreCase(firstName);
		return byFirstNameAllIgnoreCase;
	}

	@Override
	public List<Employee> getFirstNameByUsingConataing(String firstName) {
		List<Employee> byFirstNameContaining = employeeRepositery.findByFirstNameContaining(firstName);
		return byFirstNameContaining;
	}

	@Override
	public List<Employee> getFirstNameByContains(String firstName) {
		List<Employee> byFirstNameContains = employeeRepositery.findByFirstNameContains(firstName);
		return byFirstNameContains;
	}

	@Override
	public List<Employee> getByFirstNameEndingWith(String firstName) {
		List<Employee> byFirstNameEndingWith = employeeRepositery.findByFirstNameEndingWith(firstName);
		return byFirstNameEndingWith;
	}

}
