package com.jeumots.student_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jeumots.student_service.model.Student;

@Repository
public interface StudentRepository  extends JpaRepository<Student,Integer>{

	@Query("SELECT s FROM Student s WHERE s.firstName =?1")
	Optional<Student> findByFirstName(String name);

}
