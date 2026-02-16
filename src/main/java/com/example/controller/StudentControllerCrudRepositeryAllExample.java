package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Student;
import com.example.service.StudentServiceImple;

@RestController
@RequestMapping("/students")
public class StudentControllerCrudRepositeryAllExample {

	@Autowired
	private StudentServiceImple studentServiceImple;

	@PostMapping("/saved")
	public String saveStudent(@RequestBody Student student) {

		String savedToStudent = studentServiceImple.savedToStudent(student);
		return savedToStudent;
	}

	@PostMapping("/multipleStudents")
	public String savedMultipleStudent(@RequestBody List<Student> students) {
		String savedMoreThanOneStudents = studentServiceImple.savedMoreThanOneStudents(students);
		return savedMoreThanOneStudents;

	}

	@GetMapping("/{id}")
	public Student findAllById(@PathVariable("id") Integer id) {
		Student byId = studentServiceImple.getById(id);
		return byId;
	}

	@GetMapping("/data/{id}")
	public boolean dataAvailableOrNot(@PathVariable("id") Integer id) {
		boolean aviableData = studentServiceImple.isAviableData(id);
		return aviableData;
	}

	@GetMapping("/all")
	public List<Student> getAllStu() {
		List<Student> allStudents = studentServiceImple.getAllStudents();
		return allStudents;
	}

	@GetMapping("/by-ids")
	public List<Student> getAllByIdData(@RequestParam List<Integer> ids) {
		List<Student> multipleId = studentServiceImple.getMultipleId(ids);
		return multipleId;
	}

	@GetMapping("/count")
	public long countEntyties() {
		long allEntyties = studentServiceImple.allEntyties();
		return allEntyties;
	}

	@DeleteMapping("/delete/{id}")
	public void deleteStuById(@PathVariable("id") Integer id) {
		studentServiceImple.deleteStudentById(id);
	}

	@DeleteMapping("/delete")
	public void deleEntity(@RequestBody Student student) {
		studentServiceImple.deleteByEntities(student);
	}

	@DeleteMapping("/del-ids")
	public void deleteAllStudentByIds(@RequestParam List<Integer> ids) {
		studentServiceImple.deleteAllEntitiesByIds(ids);
	}

	@DeleteMapping("/del")
	public void deleteStudentByEntitiesAllDeleted(@RequestBody List<Student> students) {
		studentServiceImple.deleteAllEntitiesByEntity(students);
	}
	
	@DeleteMapping("/d")
	public void deletedAllEntitiesByItself() {
		studentServiceImple.deletAllEntities();
	}

}
