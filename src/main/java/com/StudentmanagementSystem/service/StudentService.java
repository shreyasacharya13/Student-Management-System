package com.StudentmanagementSystem.service;
import java.util.List;
import com.StudentmanagementSystem.entity.student;
public interface StudentService {
	public List<student> getAllstudents();
	public student saveStudent(student student);
	public student getById(int id);
	public void deleteById(int id);
}

