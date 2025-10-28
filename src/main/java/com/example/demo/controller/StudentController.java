package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.StudentMarks;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
	
	@Autowired
	StudentService stuService;
	
	
	@PostMapping("/jntu/exam/stu/add")
	public String addNewStdent(@RequestBody StudentMarks stu) {
		
		
		
		stuService.saveNewStudent(stu);
		
		
		return "successfully saved student";
	}
	

}
