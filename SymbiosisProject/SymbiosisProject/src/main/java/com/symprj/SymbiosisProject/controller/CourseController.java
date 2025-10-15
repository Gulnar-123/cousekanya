package com.symprj.SymbiosisProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.symprj.SymbiosisProject.model.Course;
import com.symprj.SymbiosisProject.model.Course;
import com.symprj.SymbiosisProject.service.CourseService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class CourseController {
	@Autowired
	private CourseService es;
	
	@GetMapping("/course")
	public List<Course> getallemps()
	{
		List<Course> ls=es.getAll();
		return ls;
	}
	
	@PostMapping("/course")
	public ResponseEntity<Course> addem(@Valid @RequestBody Course e)
	{
	Course em=es.insert(e);
		return new ResponseEntity<Course>(em,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/course/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		es.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/course/{id}")
	public ResponseEntity<Course> update(@PathVariable("id")int id,@Valid @RequestBody Course emp)
	{
		Course em=es.update(id, emp);
		return new ResponseEntity<Course>(em,HttpStatus.OK);
	}
	
	@GetMapping("/course/{id}")
	public ResponseEntity<Course> search(@PathVariable("id")int id)
	{
		Course em=es.search(id);
		return new ResponseEntity<Course>(em,HttpStatus.OK);
	}
}
