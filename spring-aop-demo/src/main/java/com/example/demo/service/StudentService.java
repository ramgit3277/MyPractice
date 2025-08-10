package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Student;

@Service
public class StudentService {
	public Student getStudentDetails(String name) {
		System.out.println("Employee Created");
		return new Student(1,name,24);
	}
}
