package com.jsp.sms.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.sms.entity.Student;
import com.jsp.sms.repository.StudentRepo;

@Service
public class StudentService {

	@Autowired
	private StudentRepo studentRepo;

	public Map<String, Object> addStudents(List<Student> students) {

		for (Student student : students) {
			if (studentRepo.existsByName(student.getName())) {
				throw new IllegalArgumentException(student.getName() + " already exists");
			}
		}

		studentRepo.saveAll(students);

		return Map.of("message", "Students added successfully");
	}

	public Map<String, Object> getStudents() {
		List<Student> students = studentRepo.findAll();

		if (students.isEmpty()) {
			throw new NoSuchElementException("No Students Present");
		}

		return Map.of("message", "Students Found", "students", students);
	}

	public Map<String, Object> getById(Long id) {
		Student student = studentRepo.findById(id)
				.orElseThrow(() -> new NoSuchElementException("No student found with id " + id));

		return Map.of("message", "Student Found", "student", student);
	}

	public void deleteById(Long id) {
		studentRepo.deleteById(id);
	}

	public Map<String, Object> updateCompletely(Long id, Student student) {
		Student existing = studentRepo.findById(id)
				.orElseThrow(() -> new NoSuchElementException("No student found with id " + id));

		student.setId(existing.getId());
		Student updated = studentRepo.save(student);

		return Map.of("message", "Student updated successfully", "student", updated);
	}
}