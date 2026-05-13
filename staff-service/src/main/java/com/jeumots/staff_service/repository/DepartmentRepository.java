package com.jeumots.staff_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jeumots.staff_service.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Integer>{
	
	@Query("select d from Department d where departmentName=?1")
	public Optional<Department> findByDepartmentName(String name);

}
