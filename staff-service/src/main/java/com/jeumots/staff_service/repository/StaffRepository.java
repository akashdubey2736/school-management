package com.jeumots.staff_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jeumots.staff_service.model.Staff;

@Repository
public interface StaffRepository extends JpaRepository<Staff,Integer>{
	
	@Query("SELECT e FROM Staff e WHERE e.firstName=?1")
	public Optional<Staff> FindByFirstName(String firstName);

}
