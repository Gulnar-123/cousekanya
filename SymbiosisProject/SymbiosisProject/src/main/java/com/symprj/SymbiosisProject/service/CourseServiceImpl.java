package com.symprj.SymbiosisProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symprj.SymbiosisProject.exception.ResourceNotFoundException;
import com.symprj.SymbiosisProject.model.Course;

import com.symprj.SymbiosisProject.repository.CourseRepository;

@Service

public class CourseServiceImpl implements CourseService {

	@Autowired
	@Qualifier("couRepo")
	private CourseRepository couRepo;
	
	@Override
	public Course insert(Course r) {
		// TODO Auto-generated method stub
		return couRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Course r=couRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found "+id));
		couRepo.deleteById(id);
		
	}

	@Override
	public Course update(int id, Course r) {
		Course rold=couRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found "+id));
		rold.setCoursename(r.getCoursename());
		rold.setDuration(r.getDuration());
		rold.setPhoto(r.getPhoto());
		rold.setSyllabus(r.getSyllabus());
		return couRepo.save(rold);
	}

	@Override
	public Course search(int id) {
	Course rold=couRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Not found "+id));
		
		return rold;
	}

	@Override
	public List<Course> getAll() {
		// TODO Auto-generated method stub
		return couRepo.findAll();
	}

}
