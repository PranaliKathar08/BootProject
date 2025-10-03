package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repoInterface.HomeRepo;

@Service
public class HomeService {
	
	@Autowired
	HomeRepo hr;

	public void saveData(Student s) {
		hr.save(s);
		
	}

	public List<Student> getData() {
		List<Student> li = (List<Student>) hr.findAll();
		return li;
	}

	
	public Optional<Student> getById(int id) {
		
		return hr.findById(id);
	}

	public void deleteData(int id) {
		hr.deleteById(id);
		
	}

	

}
