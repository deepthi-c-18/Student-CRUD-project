package com.spring_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.spring_crud.entity.Student;
import com.spring_crud.repository.StudentRepo;


@Controller
public class StudentController {
	@Autowired
	StudentRepo repo; // internally it will implements the object  or properties of interface  like A->B
	                                                                                              // \|
	                                                                                              //->C
	
	@GetMapping({"/","/main"})  // 
	public String loadMain() {
		return "main.html";
	}
	@GetMapping("/add")
	public String loadAdd() {
		return "add.html";
		
	}
	@PostMapping("/add")
	public String add(Student student,RedirectAttributes attibutes) {
		repo.save(student);
		attibutes.addFlashAttribute("message", "Record Added Successfully");
		return "redirect:/main";
	}
	
	@GetMapping("/manage")
	public String manage(ModelMap map) {
		List<Student> list=repo.findAll();
		map.put("list", list);
		return "view.html";
	}
		
	@GetMapping("/delete")
	public String delete(@RequestParam("id") Integer id,RedirectAttributes attributes) {
		repo.deleteById(id);
		attributes.addFlashAttribute("message","Record Deleted Successfully");
		return "redirect:/manage";
		
	}
	@GetMapping("/edit")
	public String edit(@RequestParam("id") Integer id,ModelMap map) {
		Student student =repo.findById(id).orElseThrow();
		map.put("student", student);
		return "edit.html";
	}
	@PostMapping("/update")
	public String update(Student student,RedirectAttributes attributes) {
		repo.save(student);
		attributes.addFlashAttribute("message", "Data updated Successfully");
		return "redirect:/manage";
	}
}
