package com.symprj.SymbiosisProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symprj.SymbiosisProject.exception.ResourceNotFoundException;
import com.symprj.SymbiosisProject.model.Admission;
import com.symprj.SymbiosisProject.repository.AdmissionRepository;

@Service
public class AdmissionServiceImpl implements AdmissionService {
	@Autowired
	@Qualifier("admRepo")
	private AdmissionRepository admRepo;

	@Override
	public Admission insert(Admission r) {
		// TODO Auto-generated method stub
		return admRepo.save(r);
	}

	@Override
	public void delete(int id) {
		Admission r = admRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found " + id));
		admRepo.deleteById(id);

	}

	@Override
	public Admission update(int id, Admission r) {
		Admission rold = admRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found " + id));
		rold.setCollegename(r.getCollegename());
		rold.setCoursename(r.getCoursename());
		rold.setEmailid(r.getEmailid());
		rold.setQualification(r.getQualification());
		return admRepo.save(rold);
	}

	@Override
	public Admission search(int id) {
		Admission rold = admRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found " + id));

		return rold;
	}

	@Override
	public List<Admission> getAll() {
		// TODO Auto-generated method stub
		return admRepo.findAll();
	}
}
