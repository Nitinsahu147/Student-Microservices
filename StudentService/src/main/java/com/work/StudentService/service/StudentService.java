package com.work.StudentService.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.work.StudentService.dto.StudentResponse;
import com.work.StudentService.entity.Student;
import com.work.StudentService.repository.StudentRepository;

import lombok.AllArgsConstructor;
import com.work.StudentService.dto.Address;
import com.work.StudentService.dto.Marks;

@Service
@AllArgsConstructor
public class StudentService {

	private StudentRepository repo;

	private WebClient.Builder webClientBuilder;

	public List<Student> getAllStudents() {
		return repo.findAll();
	}

	public Student saveStudent(Student student) {
		return repo.save(student);
	}

	public StudentResponse getOne(Long id) {

		Student student =
				repo.findById(id)
				.orElseThrow(() ->
				new RuntimeException("Student Not Found"));

		Address address =
				webClientBuilder.build()
				.get()
				.uri("http://ADDRESSSERVICE/address/student/" + id)
				.retrieve()
				.bodyToMono(Address.class)
				.block();

		Marks marks =
				webClientBuilder.build()
				.get()
				.uri("http://MARKSERVICE/marks/student/" + id)
				.retrieve()
				.bodyToMono(Marks.class)
				.block();

		return new StudentResponse(
				student.getId(),
				student.getName(),
				student.getAge(),
				student.getRollNo(),
				address,
				marks);
	}
}