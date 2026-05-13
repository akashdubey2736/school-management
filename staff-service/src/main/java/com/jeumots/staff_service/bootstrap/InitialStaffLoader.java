package com.jeumots.staff_service.bootstrap;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jeumots.staff_service.model.Department;
import com.jeumots.staff_service.model.Staff;
import com.jeumots.staff_service.repository.DepartmentRepository;
import com.jeumots.staff_service.repository.StaffRepository;

@Component
public class InitialStaffLoader implements CommandLineRunner{

	@Autowired
	StaffRepository staffRepo;
	
	@Autowired
	DepartmentRepository deptRepo;

	
	@Override
	public void run(String... args) throws Exception {
		
		if(staffRepo.count()>0) {
			System.out.println("Staff data already exist, skipping the load");
		}else {
			
			Department itDept=new Department("Education","EDU001");
			deptRepo.save(itDept);
			Department adminDept= new Department("Admin","AD001");
			deptRepo.save(adminDept);
			
			
			
			
			List<Staff> empList= new ArrayList<>(List.of(
					new Staff("Jacob","Yu","jacob.yu@gmail.com",1000.00,"Palm Spring",null,"Manhattan","New York",true,itDept),
					new Staff("Randy","Orton","randy.orton@gmail.com",800.00,"Costal road",null,"Manhattan","New York",true,itDept),
					new Staff("Shawn","Michaels","Shawn.Michaels@gmail.com",1100.00,"Grant road",null,"Harvester","New Jersy",true,itDept),
					new Staff("Big","Antony","big.antony@gmail.com",500.00,"18th Main",null,"Kantuky","New Jersey",true,adminDept)
					));	
			
			
			staffRepo.saveAll(empList);
			System.out.println("Initial staff data loaded successfully!!");
			
		}
		
		
		
	}

}
