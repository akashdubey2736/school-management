package com.jeumots.grade_management.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
public class Grades {
	
	@Id
	@JsonProperty("grade")
	private int grade;
	@JsonProperty("mandatorySubject1")
	private String mandatorySubject1;
	@JsonProperty("mandatorySubject2")
	private String mandatorySubject2;
	@JsonProperty("mandatorySubject3")
	private String mandatorySubject3;
	@JsonProperty("mandatorySubject4")
	private String mandatorySubject4;
	@JsonProperty("optionalSubject1")
	private List<String> optionalSubject1;
	@JsonProperty("optionalSubject2")
	private List<String> optionalSubject2;
	
	
	

}
