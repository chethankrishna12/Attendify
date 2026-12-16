package com.chetu.Attendify.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.chetu.Attendify.entity.Student;
import com.chetu.Attendify.repo.StudentRepository;

@Service
public class StudentService {

	@Autowired
	StudentRepository studentrepo;

	public Student save(@RequestBody Student s) {
		return studentrepo.save(s);
	}

	public List<Student> findAll() {
		return studentrepo.findAll();
	}

	public Student findById(@PathVariable Long id) {
		Optional<Student> s = studentrepo.findById(id);

		if (s.isPresent()) {
			return s.get();
		}
		throw new RuntimeException("Student with id:" + id + " Not found");
	}

	public Student update(@PathVariable Long id, @RequestBody Student s) {
		Optional<Student> exist = studentrepo.findById(id);
		if (exist.isPresent()) {
			Student std = exist.get();

			if (s.getName() != null) {
				std.setName(s.getName());
			}
			if (s.getEmail() != null) {
				std.setEmail(s.getEmail());
			}
			if (s.getMobile() != null) {
				std.setMobile(s.getEmail());
			}

			return studentrepo.save(std);

		}
		throw new RuntimeException("Student with id:" + id + " Not found");

	}

	public void deleteAll() {
		studentrepo.deleteAll();
	}

	public Student deleteById(@PathVariable Long id) {
		Optional<Student> s = studentrepo.findById(id);

		if (s.isPresent()) {
			studentrepo.deleteById(id);
		}
		throw new RuntimeException("Student with id:" + id + " Not found");
	}

}
