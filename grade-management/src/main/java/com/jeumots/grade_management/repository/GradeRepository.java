package com.jeumots.grade_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jeumots.grade_management.model.Grades;

public interface GradeRepository extends JpaRepository<Grades,Integer>{

}
