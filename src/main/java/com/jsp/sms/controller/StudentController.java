package com.jsp.sms.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.jsp.sms.entity.Student;
import com.jsp.sms.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Map<String, Object> save(@RequestBody List<Student> students) {
		return studentService.addStudents(students);
	}

	@GetMapping
	public Map<String, Object> getStudents() {
		return studentService.getStudents();
	}

	@GetMapping("/{id}")
	public Map<String, Object> getById(@PathVariable Long id) {
		return studentService.getById(id);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		studentService.deleteById(id);
	}

	@PutMapping("/{id}")
	public Map<String, Object> update(@PathVariable Long id, @RequestBody Student student) {
		return studentService.updateCompletely(id, student);
	}
}