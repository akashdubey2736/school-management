package com.jeumots.student_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeumots.student_service.exceptions.StudentExceptionsHandler;
import com.jeumots.student_service.exceptions.StudentNotFoundException;
import com.jeumots.student_service.model.Student;
import com.jeumots.student_service.repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository studentRepo;

	
	
	public List<Student> getStudents() {
		return studentRepo.findAll();
		
	}

	public Student getStudentById(int id) {
		return studentRepo.findById(id).orElseThrow(()->
		new StudentNotFoundException("No student found with id :"+id));
	}

	@Transactional
	public Student addStudent(Student student) {
		return studentRepo.save(student);
		
	}

	public Student getStudentByFirstName(String name) {
		return studentRepo.findByFirstName(name).orElseThrow(()->
			new StudentNotFoundException("No student found with name :"+name));
		
			
	}

	@Transactional
	public void deleteStudent(int id) {
		if(studentRepo.existsById(id)) {
			studentRepo.deleteById(id);
		}else {
			new StudentNotFoundException("No student found with id :"+id);
		}
		
		
	}

	@Transactional
	public void updateStudent(Student student) {
		if(studentRepo.existsById(student.getId())) {
			studentRepo.save(student);
		}else {
			new StudentNotFoundException("No student found with id :"+student.getId());
		}
		
		
	}
	

}
