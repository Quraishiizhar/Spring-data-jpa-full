package com.example.service;

import java.util.List;

import com.example.entity.Student;

public interface StudentService {

	public String savedToStudent(Student student);

	public String savedMoreThanOneStudents(List<Student> students);

	public Student getById(Integer id);

	public boolean isAviableData(Integer id);

	public List<Student> getAllStudents();

	public List<Student> getMultipleId(List<Integer> ids);

	public long allEntyties();

	public void deleteStudentById(Integer id);

	public void deleteByEntities(Student student);

	public void deleteAllEntitiesByIds(List<Integer> ids);

	public void deleteAllEntitiesByEntity(List<Student> students);
	
	public void deletAllEntities();

}
