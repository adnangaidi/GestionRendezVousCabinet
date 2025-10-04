package com.gestion.rendezvous.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.gestion.rendezvous.model.Medecin;
import com.gestion.rendezvous.repository.MedecinRepository;

public class MedecinService {
	private MedecinRepository medecinrepository;
	@Autowired
	public MedecinService(MedecinRepository medecinrepository) {
		this.medecinrepository=medecinrepository;
	}
	
	public Medecin getMedecinById(Long id) {
		return medecinrepository.findById(id).orElse(null);
	}

}
