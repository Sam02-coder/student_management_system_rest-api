package com.jsp.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jsp.sms.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {
	boolean existsByName(String name);
}