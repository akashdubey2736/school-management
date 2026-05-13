package com.jeumots.staff_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeumots.staff_service.exceptions.DepartmentNotFoundException;
import com.jeumots.staff_service.model.Department;
import com.jeumots.staff_service.repository.DepartmentRepository;

@Service
public class DepartmentService {
	
	@Autowired
	DepartmentRepository deptRepo;

	public List<Department> getAllDeptDetails() {
		return deptRepo.findAll();
		
	}

	public Department getDeptDetails(String name) {
		return deptRepo.findByDepartmentName(name).
				orElseThrow(()-> new DepartmentNotFoundException("No department exist with input name!!"));
		
	}

	public Department saveDepartment(Department dept) {
		return deptRepo.save(dept);
		
	}

	public Department updateDepartment(Department dept) {
		
		if(deptRepo.findById(dept.getDepartmentId()) != null) {
			throw new DepartmentNotFoundException("No department exist as enetered!!");
			
		}else {
			return deptRepo.save(dept);
		}
	
		}

	public void deleteDepartment(int id) {
		if(deptRepo.findById(id) != null) {
			throw new DepartmentNotFoundException("No department exist as enetered!!");
			
		}else {
			deptRepo.deleteById(id);
		}
	
		
	}

}
