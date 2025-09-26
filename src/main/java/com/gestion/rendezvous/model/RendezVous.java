package com.gestion.rendezvous.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Entity
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @ToString
public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "date_rdv")
    private LocalDate date;


    @Column(nullable = false, name = "heure_rdv")
    private LocalTime heure;
    private int duree;
    private String type_consultation;
    private String motif;
    private String status;
    private Date date_creation;
    private Date date_modification;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "rendezVous"})
    private Medecin medecin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "rendezVous"})
    private Patient patient;

    @OneToOne(mappedBy = "rendezVous")
    private Consultation consultation;

}
