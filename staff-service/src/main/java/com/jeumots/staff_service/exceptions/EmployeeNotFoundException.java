package com.jeumots.staff_service.exceptions;

public class EmployeeNotFoundException extends RuntimeException{
	
	private String message;

	public EmployeeNotFoundException(String message) {
		super();
		this.message = message;
	}
	

}
