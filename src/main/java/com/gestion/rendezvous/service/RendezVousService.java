package com.gestion.rendezvous.service;

import com.gestion.rendezvous.model.Medecin;
import com.gestion.rendezvous.model.RendezVous;
import com.gestion.rendezvous.repository.MedecinRepository;
import com.gestion.rendezvous.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RendezVousService {
    private final RendezVousRepository rendezVousRepository;
    private final MedecinRepository medecinRepository;
    @Autowired
    public RendezVousService(RendezVousRepository rendezVousRepository,MedecinRepository medecinRepository) {
        this.rendezVousRepository = rendezVousRepository;
        this.medecinRepository = medecinRepository;
    }

    public List<RendezVous> getAllRendezVous(){
        return rendezVousRepository.findAll();
    }

    public Optional<RendezVous> getRendezVousById(Long id){
     return rendezVousRepository.findById(id);
    }

    public RendezVous saveRendezVous(RendezVous rendezVous){
        return rendezVousRepository.save(rendezVous);
    }

    public List<RendezVous> getAllRendezVousDeMedecin(Long medecin_id){
        Medecin medecin = medecinRepository.findById(medecin_id).orElseThrow(()-> new RuntimeException("Medecin not trouve"));
        return rendezVousRepository.findByMedecin(medecin);
    }

    public RendezVous updateRendezVous(RendezVous rendezVous){
        return rendezVousRepository.save(rendezVous);
    }

    public void deleteRendezVous(Long id){
        rendezVousRepository.deleteById(id);
    }

}
