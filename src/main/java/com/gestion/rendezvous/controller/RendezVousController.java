package com.gestion.rendezvous.controller;

import com.gestion.rendezvous.model.Consultation;
import com.gestion.rendezvous.model.Medecin;
import com.gestion.rendezvous.model.Patient;
import com.gestion.rendezvous.model.RendezVous;
import com.gestion.rendezvous.service.ConsultationService;
import com.gestion.rendezvous.service.MedecinService;
import com.gestion.rendezvous.service.PatientService;
import com.gestion.rendezvous.service.RendezVousService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rendezvous")
public class RendezVousController {
    private final RendezVousService rendezVousService;
    private final MedecinService medecinservice;
    private final PatientService patientservice;
    private final ConsultationService consultationservice;
    @Autowired
    public RendezVousController(RendezVousService rendezVousService,MedecinService medecinservice,
    		PatientService patientservice,ConsultationService consultationservice) {
        this.rendezVousService = rendezVousService;
        this.medecinservice=medecinservice;
        this.patientservice=patientservice;
        this.consultationservice=consultationservice;
    }

    @GetMapping
    public List<RendezVous> getAllRendezVous() {
        return rendezVousService.getAllRendezVous();
    }

    @GetMapping("/medecin/{medecinId}")
    public ResponseEntity<List<RendezVous>> getRendezVousByMedecin(@PathVariable Long medecinId) {
        try {
            List<RendezVous> rendezVous = rendezVousService.getAllRendezVousDeMedecin(medecinId);
            return ResponseEntity.ok(rendezVous);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @PostMapping
    public ResponseEntity<String> setRendezvous(@RequestParam(name = "medecin_id") Long medecin_id,
    		@RequestParam(name = "patient_id") Long patient_id,@RequestParam(name="consultation_id") Long consultation_id,
    		@RequestParam(name="date") LocalDate date,@RequestParam(name="typeConsultation") String type_consultation,
    		@RequestParam(name="time") LocalTime time,@RequestParam(name="motif") String motif){
    	Medecin med=medecinservice.getMedecinById(medecin_id);
    	Patient pat=patientservice.getPatient(patient_id);
    	Consultation con=consultationservice.getConsultation(consultation_id);
 
    	RendezVous rdv=new RendezVous();
    	rdv.setMedecin(med);
    	rdv.setPatient(pat);
    	rdv.setDuree(15);
    	rdv.setDate(date);
    	rdv.setHeure(time);
    	rdv.setMotif(motif);
    	rdv.setTypeConsultation(type_consultation);
    	rdv.setConsultation(con);
    	
    	
    	rendezVousService.saveRendezVous(null);
    	
    	return ResponseEntity.ok("salam");
    	
    }


}
