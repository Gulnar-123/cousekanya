package com.symprj.SymbiosisProject.service;

import java.util.List;

import com.symprj.SymbiosisProject.model.Course;


public interface CourseService {
	Course insert(Course r);
	void delete(int id);
	Course update(int id,Course r);
	Course search(int id);
	List<Course> getAll();
}
