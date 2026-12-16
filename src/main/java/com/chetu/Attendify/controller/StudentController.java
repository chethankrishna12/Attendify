package com.chetu.Attendify.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.chetu.Attendify.entity.Student;
import com.chetu.Attendify.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	StudentService service;

	@PostMapping("/reg")
	public Student save(@RequestBody Student s) {
		return service.save(s);
	}

	@GetMapping("/find")
	public List<Student> findAll() {
		return service.findAll();
	}

	@GetMapping("/find/{id}")
	public Student findById(@PathVariable Long id) {
		return service.findById(id);
	}

	@PostMapping("/update/{id}")
	public Student update(@PathVariable Long id, @RequestBody Student s) {
		return service.update(id, s);
	}

	@DeleteMapping("/delete")
	public void delete() {
		service.deleteAll();
	}

	@DeleteMapping("/delete/{id}")
	public void deleteById(@PathVariable Long id) {
		service.deleteById(id);
	}
}
