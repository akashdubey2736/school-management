package com.jeumots.student_service.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jeumots.student_service.dto.StudentDTO;
import com.jeumots.student_service.model.Student;
import com.jeumots.student_service.service.StudentMapper;
import com.jeumots.student_service.service.StudentService;

@RestController
@RequestMapping("api/students")
public class StudentController {
	
	@Autowired
	StudentService  studentService;
	
	@Autowired
	StudentMapper studentMapper;
	
	@GetMapping
	public ResponseEntity<List<Student>> getStudents(@RequestParam(required=false) String name) {
		if(name==null) {
			List<Student> students=studentService.getStudents();
			return ResponseEntity.ok(students);
		}
		else {
			List<Student> list= new ArrayList<>();
			list.add(studentService.getStudentByFirstName(name));
			 return ResponseEntity.ok(list);
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id) {
		Student student=studentService.getStudentById(id);
		return ResponseEntity.ok(student);
	}
	
	@GetMapping("/getPersonalInfo/{id}")
	public ResponseEntity<StudentDTO> getPersonalInfo(@PathVariable int id){
		
		Student student=studentService.getStudentById(id);
		StudentDTO details=studentMapper.toStudentDTO(student);
		return ResponseEntity.ok(details);
		
	}
	

	@PostMapping
	public void addStudent(@RequestBody Student student) {
		studentService.addStudent(student);
		
	}
	
	@DeleteMapping("/{id}")
	public void deleteStudent(@PathVariable int id) {
		studentService.deleteStudent(id);
		
	}
	
	@PutMapping
	public ResponseEntity<Student> updateStudent(@RequestBody Student student) {
		studentService.updateStudent(student);
		return ResponseEntity.ok(student);
		
	}
	
	
	

}
