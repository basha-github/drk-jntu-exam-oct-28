package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.StudentMarks;
import com.example.demo.repo.StudentRepo;

@Service
public class StudentService {
	
	
	@Autowired
	StudentRepo stuRepo;

	public void saveNewStudent(StudentMarks stu) {
	
		stuRepo.save(stu);
	}

}
