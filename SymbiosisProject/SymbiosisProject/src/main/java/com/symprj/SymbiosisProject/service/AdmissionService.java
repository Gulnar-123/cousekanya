package com.symprj.SymbiosisProject.service;

import java.util.List;

import com.symprj.SymbiosisProject.model.Admission;


public interface AdmissionService {
	Admission insert(Admission r);
	void delete(int id);
	Admission update(int id,Admission r);
	Admission search(int id);
	List<Admission> getAll();
}
