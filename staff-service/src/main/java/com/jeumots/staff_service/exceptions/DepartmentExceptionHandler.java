package com.jeumots.staff_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class DepartmentExceptionHandler {
	
	
	@ExceptionHandler(DepartmentNotFoundException.class)
	public ProblemDetail DepartmentNotFoundExceptionHandler(Exception ex) {
		
		return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
		
	}

}
