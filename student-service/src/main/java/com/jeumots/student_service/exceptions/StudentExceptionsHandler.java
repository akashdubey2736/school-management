package com.jeumots.student_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class StudentExceptionsHandler extends RuntimeException {
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ProblemDetail handleStudentNotFoundException(StudentNotFoundException ex) {
		
//		return ErrorDto.builder()
//				.status("Fail")
//				.errorMessage(ex.getMessage())
//				.statusCode(HttpStatus.INTERNAL_SERVER_ERROR).build();
		
		return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, 
				ex.getMessage());
	}

}
