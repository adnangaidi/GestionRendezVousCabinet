package com.gestion.rendezvous;

import com.gestion.rendezvous.model.Medecin;
import com.gestion.rendezvous.model.Patient;
import com.gestion.rendezvous.model.RendezVous;
import com.gestion.rendezvous.repository.MedecinRepository;
import com.gestion.rendezvous.repository.PatientRepository;
import com.gestion.rendezvous.repository.RendezVousRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class GestionRendezVousApplication   {

    public static void main(String[] args) {

        SpringApplication.run(GestionRendezVousApplication.class, args);
    }
    @Bean
    public CommandLineRunner start(MedecinRepository medecinRepository, PatientRepository patientRepository, RendezVousRepository rendezVousRepository) {
        return args->{
            RendezVous rdv1 = new RendezVous();
            RendezVous rdv2 = new RendezVous();

            Medecin m1 = new Medecin();
            Medecin m2 = new Medecin();

            Patient p1 = new Patient();
            m1.setNom("jamal");
            m1.setPrenom("pra");
            m1.setEmail("jamal@gmail.com");

            m2.setNom("igam");
            m2.setPrenom("pra");
            m2.setEmail("igamane@gmail.com");


            p1.setNom("ibra");
            p1.setPrenom("fer");
            p1.setEmail("ibra@gmail.com");
            p1.setNum_patient(UUID.randomUUID().toString());
            medecinRepository.save(m1);
            medecinRepository.save(m2);
            patientRepository.save(p1);

            rdv1.setMedecin(m1);
            rdv1.setPatient(p1);
            rdv1.setDuree(15);
            rdv1.setDate(LocalDate.now());
            rdv1.setHeure(LocalTime.now());
            rdv1.setMotif("accident");

            rdv2.setMedecin(m2);
            rdv2.setPatient(p1);
            rdv2.setDuree(15);
            rdv2.setDate(LocalDate.now());
            rdv2.setHeure(LocalTime.now());
            rdv2.setMotif("consultation");
            List<RendezVous> rendezVousList=new ArrayList<>();
            rendezVousList.add(rdv1);
            rendezVousList.add(rdv2);


            rendezVousRepository.saveAll(rendezVousList);



        };
    }

}
