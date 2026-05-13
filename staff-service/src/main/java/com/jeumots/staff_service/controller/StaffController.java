package com.jeumots.staff_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jeumots.staff_service.model.Staff;
import com.jeumots.staff_service.service.StaffService;

@RestController
@RequestMapping("/api/staff")
public class StaffController {
	
	@Autowired
	StaffService staffService;
	
	@GetMapping("/{id}") 
	public Staff getEmployeeById(@PathVariable int id){
		
		return staffService.getEmployeeById(id);
	
		
	}
	
	@GetMapping 
	public List<Staff> getAllEmployee(@RequestParam(required=false) String firstName){
		
		if(firstName==null) {
			return staffService.getAllEmployee();
		}else {
			return List.of(staffService.getEmployeeByFirstName(firstName));
		}
		
	}
	
	@PostMapping
	public ResponseEntity<HttpStatus> saveEmployee(@RequestBody Staff employee) {
		
		staffService.saveEmployee(employee);
		return ResponseEntity.ok(HttpStatus.CREATED);
		
	}
	
	@PutMapping
	public ResponseEntity<Staff> updateEmployee(@RequestBody Staff employee) {
		
		staffService.updateEmployee(employee);
		return ResponseEntity.ok(employee);
		
	}
	
	@PutMapping("{id}")
	public ResponseEntity<HttpStatus> deleteEmployee(@PathVariable int id) {
		
		staffService.deleteEmployee(id);
		return ResponseEntity.ok(HttpStatus.CREATED);
		
	}
		
	
	
	

}
