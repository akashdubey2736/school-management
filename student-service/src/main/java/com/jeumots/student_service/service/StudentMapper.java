package com.jeumots.student_service.service;

import org.springframework.stereotype.Service;

import com.jeumots.student_service.dto.StudentDTO;
import com.jeumots.student_service.model.Student;

@Service
public class StudentMapper {
	
	public StudentDTO toStudentDTO(Student student) {
		return new StudentDTO(student.getId(),
				student.getFirstName()+" "+student.getLastName(),
				student.getAge(),
				student.getGender(),
				student.getEmailId(),
				student.getContactNo(),
				student.getFatherName(),
				student.getMotherName(),
				student.getAddressLine1()+", "+student.getAddressLine2()+", "
				+student.getCity()+", "+student.getProvince());
				
				
				
		
		
		
	}
	
	

}
