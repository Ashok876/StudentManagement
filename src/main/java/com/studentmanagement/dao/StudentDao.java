package com.studentmanagement.dao;

import java.util.List;

import com.studentmanagement.entities.Student;

public interface StudentDao {

	public void saveStudent(Student student);
	
	public Student getStudentById(int id);
	
	public List<Student> getAllStudent();
	
	public void updateStudent(Student student);
	
	public void deleteStudent(int id);
	
}
