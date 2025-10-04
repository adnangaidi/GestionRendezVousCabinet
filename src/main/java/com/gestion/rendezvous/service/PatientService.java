package com.gestion.rendezvous.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.gestion.rendezvous.model.Patient;
import com.gestion.rendezvous.repository.PatientRepository;

public class PatientService {
	
	private final PatientRepository patientrepository;
	@Autowired
	public PatientService(PatientRepository patientrepository) {
		this.patientrepository=patientrepository;
	}
	
	public Patient getPatient(Long id) {
		return  patientrepository.findById(id).orElse(null);
	}
	

}
