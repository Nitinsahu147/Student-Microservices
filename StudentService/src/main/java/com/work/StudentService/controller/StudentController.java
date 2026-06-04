package com.work.StudentService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.work.StudentService.dto.StudentResponse;
import com.work.StudentService.entity.Student;
import com.work.StudentService.service.StudentService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/student")
@AllArgsConstructor
public class StudentController {

	private StudentService service;

	@GetMapping
	public List<Student> getAll() {
		return service.getAllStudents();
	}

	@PostMapping
	public Student save(
			@RequestBody Student student) {

		return service.saveStudent(student);
	}

	@GetMapping("/{id}")
	public StudentResponse getOne(
			@PathVariable Long id) {

		return service.getOne(id);
	}
}