package com.jeumots.staff_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class StaffExceptionHandler {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ProblemDetail EmployeeNotFoundExceptionHandler(Exception ex) {
		
		return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
		
	}


}
