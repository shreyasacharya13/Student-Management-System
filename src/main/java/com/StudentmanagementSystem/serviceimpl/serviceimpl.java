package com.StudentmanagementSystem.serviceimpl;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentmanagementSystem.entity.student;
import com.StudentmanagementSystem.service.StudentService;

@Service
public class serviceimpl implements StudentService{
	
	@Autowired
	com.StudentmanagementSystem.repository.StudentRepository StudentRepository;
	

	@Override
	public List<student> getAllstudents() {
		
		List<student> list = StudentRepository.findAll();
		return list;
	}
	@Override 
	public student saveStudent (student student) {
		return StudentRepository.save(student);
	}
	@Override
	public student getById(int id) {
		// TODO Auto-generated method stub
		return StudentRepository.findById(id).get();
	}
	@Override
	public void deleteById(int id) {
		StudentRepository.deleteById(id);	
	}
}
