package com.jeumots.grade_management.bootstrap;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.jeumots.grade_management.model.Grades;
import com.jeumots.grade_management.repository.GradeRepository;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.DeserializationFeature;

@Component
public class GradeDataLoader implements CommandLineRunner{
	
	
	@Autowired
	GradeRepository repo;


	@Override
	public void run(String... args) throws Exception {
		
		if(repo.count()>0) {
			System.out.println("Grade data already exists!!");
			return;
		}
		else {
			
			loadGrades();
		}
		
		
		
	}
	
	public void loadGrades() throws IOException {
		
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		InputStream inputStream= new ClassPathResource("data/grades.json").getInputStream();
		
		List<Grades> gradesData=objectMapper.readValue(inputStream, 
				new TypeReference<List<Grades>>() {});
		
		repo.saveAll(gradesData);
		
		
		
	}
	
	

}
