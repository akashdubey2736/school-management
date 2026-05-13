package com.jeumots.staff_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.jeumots.staff_service.model.Department;
import com.jeumots.staff_service.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
	
	@Autowired
	DepartmentService deptService;
	
	@GetMapping
	public ResponseEntity<List<Department>> getDepartment(@RequestParam(required=false) String name ){
		if(name==null) {
			return ResponseEntity.ok(deptService.getAllDeptDetails());
		}else {
			return ResponseEntity.ok(List.of(deptService.getDeptDetails(name)));
		}
		
	}
	
	@PostMapping
	public ResponseEntity<Department> saveDepartment(@RequestBody Department dept) {
		deptService.saveDepartment(dept);
		return ResponseEntity.ok(dept);
	}
	
	@PutMapping
	public ResponseEntity<Department> updateDepartment(@RequestBody Department dept) {
		deptService.updateDepartment(dept);
		return ResponseEntity.ok(dept);
	}
	
	@DeleteMapping("/{id}")
	public void deleteDepartment(@PathVariable int id ) {
		deptService.deleteDepartment(id);
	}
	
	
	

}
