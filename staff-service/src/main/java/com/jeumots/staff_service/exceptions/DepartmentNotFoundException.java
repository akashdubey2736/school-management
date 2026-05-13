package com.jeumots.staff_service.exceptions;

public class DepartmentNotFoundException extends RuntimeException{
	
	private String msg;

	public DepartmentNotFoundException(String msg) {
		super();
		this.msg = msg;
	}
	
	

}
