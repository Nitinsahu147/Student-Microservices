package com.work.MarkService.service;

import org.springframework.stereotype.Service;

import com.work.MarkService.entity.Marks;
import com.work.MarkService.repository.MarksRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MarksService {

	private MarksRepository repo;

	public Marks getByStudentId(Long studentId){
		return repo.findByStudentId(studentId);
	}

	public Marks save(Marks marks){
		return repo.save(marks);
	}
}