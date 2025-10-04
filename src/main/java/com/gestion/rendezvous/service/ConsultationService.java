package com.gestion.rendezvous.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.gestion.rendezvous.model.Consultation;
import com.gestion.rendezvous.repository.ConsoltationRepository;

public class ConsultationService {
	private ConsoltationRepository consultationrepository;
	@Autowired
	public ConsultationService(ConsoltationRepository consultationrepository) {
		this.consultationrepository=consultationrepository;
	}
	
	public Consultation getConsultation(Long id) {
		return consultationrepository.findById(id).orElse(null);
	}

}
