package com.spring_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_crud.entity.Student;

public interface StudentRepo extends JpaRepository<Student,Integer> {

}
