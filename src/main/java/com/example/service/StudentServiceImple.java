package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Student;
import com.example.repo.StudentRepositery;

@Service
public class StudentServiceImple implements StudentService {

	@Autowired
	private StudentRepositery studentRepositery;

	@Override
	public String savedToStudent(Student student) {

		Student save = studentRepositery.save(student);
		if (save == null) {
			return "Data is not saved";
		} else {
			return "Data is  successfully saved";
		}

	}

	@Override
	public String savedMoreThanOneStudents(List<Student> students) {

		String msg = "Data is not saved";

		Iterable<Student> saveAll = studentRepositery.saveAll(students);
		if (saveAll == null) {
			return msg;
		} else {
			return "Data is saved successfully in DB";
		}

	}

	@Override
	public Student getById(Integer id) {
		Student student = studentRepositery.findById(id).get();
		return student;
	}

	@Override
	public boolean isAviableData(Integer id) {
		boolean existsById = studentRepositery.existsById(id);
		if (existsById)
			return true;
		else
			return false;
	}

	@Override
	public List<Student> getAllStudents() {
		Iterable<Student> all = studentRepositery.findAll();
		return (List<Student>) all;
	}

	@Override
	public List<Student> getMultipleId(List<Integer> ids) {
		Iterable<Student> allById = studentRepositery.findAllById(ids);
		return (List<Student>) allById;

	}

	@Override
	public long allEntyties() {
		long count = studentRepositery.count();
		return count;
	}

	@Override
	public void deleteStudentById(Integer id) {
		studentRepositery.deleteById(id);
		
	}

	@Override
	public void deleteByEntities(Student student) {
		studentRepositery.delete(student);
		
	}

	@Override
	public void deleteAllEntitiesByIds(List<Integer> ids) {
		studentRepositery.deleteAllById(ids);
		
	}

	@Override
	public void deleteAllEntitiesByEntity(List<Student> students) {
		studentRepositery.deleteAll(students);
		
	}

	@Override
	public void deletAllEntities() {
		studentRepositery.deleteAll();
		
	}

}
