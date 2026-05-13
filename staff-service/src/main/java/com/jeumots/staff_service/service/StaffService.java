package com.jeumots.staff_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeumots.staff_service.exceptions.EmployeeNotFoundException;
import com.jeumots.staff_service.model.Staff;
import com.jeumots.staff_service.repository.StaffRepository;

import jakarta.transaction.Transactional;

@Service
public class StaffService {
	
	@Autowired
	StaffRepository staffRepo;

	public Staff getEmployeeById(int id) {
		
		return staffRepo.findById(id).orElseThrow(()->
		new EmployeeNotFoundException("Employee not found with id "+id));
	}

	public List<Staff> getAllEmployee() {
		 return staffRepo.findAll();
	}

	public Staff getEmployeeByFirstName(String firstName) {
		return staffRepo.FindByFirstName(firstName).orElseThrow(()->
		new EmployeeNotFoundException("Employee not found with id "+firstName));
	}

	@Transactional
	public void saveEmployee(Staff employee) {
		
		staffRepo.save(employee);
		
	}
	
	@Transactional
	public Staff updateEmployee(Staff employee) {
		
		return staffRepo.save(employee);
		
	}

	@Transactional
	public void deleteEmployee(int id) {
		
		staffRepo.deleteById(id);
		
	}

}
