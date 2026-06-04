package com.work.MarkService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.work.MarkService.entity.Marks;



@Repository
public interface MarksRepository
extends JpaRepository<Marks, Long>{

	Marks findByStudentId(Long studentId);
}