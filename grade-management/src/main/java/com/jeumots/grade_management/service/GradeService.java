package com.jeumots.grade_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeumots.grade_management.model.Grades;
import com.jeumots.grade_management.repository.GradeRepository;

@Service
public class GradeService {
	
	@Autowired
	GradeRepository repo;

	public List<Grades> getAllGradeDetails() {
		return repo.findAll();
	}

	public Optional<Grades> getGradeDetails(int id) {
		return repo.findById(id);
	}

}
