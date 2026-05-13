package com.jeumots.grade_management.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeumots.grade_management.model.Grades;
import com.jeumots.grade_management.service.GradeService;

@RestController
@RequestMapping("/api/grade")
public class GradeController {
	
	@Autowired
	GradeService service;
	
	@GetMapping
	public ResponseEntity<List<Grades>> getAllGradeDetails(){
		
		List<Grades> result=service.getAllGradeDetails();
		
		return ResponseEntity.ok(result);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Optional<Grades>> getGradeDetails(@PathVariable int id){
		
		Optional<Grades> result=service.getGradeDetails(id);
		
		return ResponseEntity.ok(result);
		
	}

}
