package com.jeumots.student_service.boostrap;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jeumots.student_service.model.Student;
import com.jeumots.student_service.repository.StudentRepository;

@Component
public class StudentDataLoader implements CommandLineRunner{
	
	@Autowired
	private StudentRepository repo;
	
	
	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("=======Intial student data load started=======");
		
		if(repo.count()>0) {
			System.out.println("Data already exist in table, skipping");
			return;
		}
		
		List<Student> intialList= new ArrayList<>(List.of(
			    new Student("Tom","Den",10,'M',5,"tom.den@gmail.com","9928099281","David",null,null,null,"NewYork City","NewYork"),
				new Student("David","Yang",11,'M',6,"david.yang@gmail.com","9928099282","John",null,null,null,"Manhattan","NewYork"),
				new Student("Ronny","Kent",10,'M',5,"ronny.kent@gmail.com","9928099283","Joseph",null,null,null,"NewYork City","NewYork"),
				new Student("Kim","Den",11,'F',6,"kim.den@gmail.com","9928099284",null,"Katy",null,null,"Manhattan","NewYork"),
				new Student("Kristen","Barley",10,'F',5,"kristen.barley@gmail.com","9928099285","Gothom",null,null,null,"Buffolo City","NewYork")
				));
		
		
		repo.saveAll(intialList);
		
		System.out.println("=======Intial student data load completed=======");
		
	}

}
