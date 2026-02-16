package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Employee;
import com.example.service.EmployeeServiceImple;

@RestController
@RequestMapping("/employee")
public class EmployeeControllerCustomeMethodJPAExample {

	@Autowired
	private EmployeeServiceImple employeeServiceImple;

	@PostMapping("save")
	public Employee savedEmployeee(@RequestBody Employee employee) {
		Employee saveEmployee = employeeServiceImple.saveEmployee(employee);
		return saveEmployee;
	}

	@GetMapping("name/{firstName}")
	public Employee getInfromatioFirstName(@PathVariable("firstName") String firstName) {
		Employee byfirstName = employeeServiceImple.getByfirstName(firstName);
		return byfirstName;
	}

	@GetMapping("/firstname-city")
	public List<Employee> getByfirstnameAndCity(@RequestParam String firstname, @RequestParam String city) {
		List<Employee> firstnameAndCity = employeeServiceImple.getFirstnameAndCity(firstname, city);
		return firstnameAndCity;
	}

	@GetMapping("/salary")
	public List<Employee> getSalaryGreaterThan(@RequestParam double salary) {
		List<Employee> salaryGreterThan = employeeServiceImple.getSalaryGreterThan(salary);
		return salaryGreterThan;
	}

	@GetMapping("/between")
	public List<Employee> getFirstNameByBetween(@RequestParam String start, @RequestParam String end) {
		List<Employee> firstNameBetween = employeeServiceImple.getFirstNameBetween(start, end);
		return firstNameBetween;
	}
	
	@GetMapping("/inn")
	public List<Employee> getFirstNameByInn(@RequestParam List<String> firstName){
		List<Employee> firstNameByIn = employeeServiceImple.getFirstNameByIn(firstName);
		return firstNameByIn;
	}
	
	@GetMapping("/ignoreCase")
	public List<Employee> getfirstNameByIgnoreCase(@RequestParam String firstName){
		List<Employee> firstNameByIgnoreCase = employeeServiceImple.getFirstNameByIgnoreCase(firstName);
		return firstNameByIgnoreCase;
	}
	
	@GetMapping("/containing")
	public List<Employee> getFirstNameByUsingContainingMethod(@RequestParam String firstName){
		List<Employee> firstNameByUsingConataing = employeeServiceImple.getFirstNameByUsingConataing(firstName);
		return firstNameByUsingConataing;
	}
	
	@GetMapping("/contains")
	public List<Employee> getFirstNameByUsingContains(@RequestParam String firstName){
		List<Employee> firstNameByContains = employeeServiceImple.getFirstNameByContains(firstName);
		return firstNameByContains;
	}
	
	@GetMapping("/endingWiths")
	public List<Employee> getByFirstNameUsingEndingWith(@RequestParam String firstName){
		List<Employee> byFirstNameEndingWith = employeeServiceImple.getByFirstNameEndingWith(firstName);
		return byFirstNameEndingWith;
	}

}
