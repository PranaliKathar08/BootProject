package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.InvalidIdException;
import com.example.demo.exception.InvalidMobException;
import com.example.demo.exception.InvalidModDateException;
import com.example.demo.exception.InvalidRegDateException;
import com.example.demo.model.Student;
import com.example.demo.service.HomeService;
import com.example.demo.validation.Validation;

@RestController
public class HomeController {
	
	@Autowired
	HomeService hs;
	
	@PostMapping("/save")
	public String saveData(@RequestBody Student s)
	{
		try {
			Validation.validId(s.getId());
		
		try
		{
			Validation.validmobno(s.getMobno());
			try
			{
				Validation.validregdate(s.getRegdate());
				hs.saveData(s);
				return "save data successfully";
			
				
			}
			catch(InvalidRegDateException e1)
			{
				return e1.getMessage();
			}
			
			
			
				
		}
		catch(InvalidMobException e)
		{
			return e.getMessage();
		}
		
		}
		catch(InvalidIdException ee)
		{
			return ee.getMessage();
		}
			
	}
	
	@GetMapping("/get")
	public List<Student> getData()
	{
		return hs.getData();
		
	}
	
	@PutMapping("/update/{id}")
	public String updateData(@RequestBody Student stu , @PathVariable int id )
	{
		Optional<Student>existing=hs.getById(id);
		try {
			
		 Validation.validId(id);
		
		if(existing.isPresent())
		{
			Student s = existing.get();
			
		try {
			
			Validation.validmobno(stu.getMobno());
			try 
			{
				Validation.validModdate(stu.getModdate());
				
			
				s.setId(stu.getId());
				s.setName(stu.getName());
				s.setAdr(stu.getAdr());
				s.setMobno(stu.getMobno());
				s.setModdate(stu.getModdate());
			
				hs.saveData(s);
			
				return "data updated";
			}
			catch(InvalidModDateException i)
			{
				return i.getMessage();
			}
		}
		catch(InvalidMobException mb)
		{
			return mb.getMessage();
		}
			 
		}
		else
		{
			return " data not found";
		}
	}
	catch(InvalidIdException ee)
	{
		return ee.getMessage();
	}
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteData(@PathVariable int id)
	{
		try {
			
		Validation.validId(id);
		hs.deleteData(id);
		return "data deleted successfully";
		}
		catch(InvalidIdException e)
		{
			return e.getMessage();
		}
	}

}
