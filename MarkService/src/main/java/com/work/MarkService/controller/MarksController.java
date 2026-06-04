package com.work.MarkService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.work.MarkService.entity.Marks;
import com.work.MarkService.service.MarksService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/marks")
@AllArgsConstructor
public class MarksController {

	private MarksService service;

	@GetMapping("/student/{studentId}")
	public Marks getByStudentId(
			@PathVariable Long studentId){

		return service.getByStudentId(studentId);
	}

	@PostMapping
	public Marks save(
			@RequestBody Marks marks){

		return service.save(marks);
	}
}