package com.StudentmanagementSystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.StudentmanagementSystem.entity.student;
import com.StudentmanagementSystem.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/shreyas")
    public String home() {
        return "home";
    }

    @GetMapping("/students")
    public String getAllstudents(Model model) {
        model.addAttribute("students", service.getAllstudents());
        return "students"; 
    }

    @GetMapping("/students/new")
    public String createStudentForm(Model model) {
        student student = new student();
        model.addAttribute("student", student);
        return "create-student";
    }
    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") student student) {
    	service.saveStudent(student);
    	return "redirect:/students";
    }
    @GetMapping("/students/edit{id}")
    public String editStudentForm(@PathVariable int id, Model model) {
    	model.addAttribute("student", service.getById(id));
    	return "edit_student";
    }
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id, @ModelAttribute("student") student student) {
    	student existingStudent = service.getById(id);
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		service.saveStudent(existingStudent);
		return "redirect:/students";
    }
    @GetMapping("/students/{id}")
    public String deleteById(@PathVariable int id) {
    	service.deleteById(id);
    	return "redirect:/students";
    }
    
}



