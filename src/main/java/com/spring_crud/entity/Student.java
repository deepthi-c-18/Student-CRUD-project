package com.spring_crud.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // it will generate unique ID 
	private int id;
	private String name;
	private String address;
    private Long phone;
	private LocalDate dob;
	
}
