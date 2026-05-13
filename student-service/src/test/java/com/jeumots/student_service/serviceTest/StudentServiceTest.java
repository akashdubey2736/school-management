package com.jeumots.student_service.serviceTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.jeumots.student_service.model.Student;
import com.jeumots.student_service.repository.StudentRepository;
import com.jeumots.student_service.service.StudentService;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
	
	@Mock
	StudentRepository studentRepository;
	
	@InjectMocks
	StudentService studentService;
	
	@Test
	void addStudentTest() {
		System.out.println("Student service test");
		Student student= new Student();
		Mockito.when(studentRepository.save(student)).thenReturn(student);
		Student savedStudent=studentService.addStudent(student);
		
		
	}

}
