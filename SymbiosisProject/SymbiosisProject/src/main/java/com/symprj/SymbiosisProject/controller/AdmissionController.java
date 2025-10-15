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

import com.symprj.SymbiosisProject.model.Admission;
import com.symprj.SymbiosisProject.service.AdmissionService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class AdmissionController {
	@Autowired
	private AdmissionService es;
	
	@GetMapping("/admission")
	public List<Admission> getallemps()
	{
		List<Admission> ls=es.getAll();
		return ls;
	}
	
	@PostMapping("/admission")
	public ResponseEntity<Admission> addem(@Valid @RequestBody Admission e)
	{
	Admission em=es.insert(e);
		return new ResponseEntity<Admission>(em,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/admission/{id}")
	public ResponseEntity<Void> del(@PathVariable("id") int id)
	{
		es.delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@PutMapping("/admission/{id}")
	public ResponseEntity<Admission> update(@PathVariable("id")int id,@Valid @RequestBody Admission emp)
	{
		Admission em=es.update(id, emp);
		return new ResponseEntity<Admission>(em,HttpStatus.OK);
	}
	
	@GetMapping("/admission/{id}")
	public ResponseEntity<Admission> search(@PathVariable("id")int id)
	{
		Admission em=es.search(id);
		return new ResponseEntity<Admission>(em,HttpStatus.OK);
	}
}
