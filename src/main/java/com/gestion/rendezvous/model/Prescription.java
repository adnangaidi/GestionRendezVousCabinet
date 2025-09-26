package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDate;

@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString
public class Prescription {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom_medicament;
    private int duree;
    private String instruction;
    private LocalDate date_debut;
    private LocalDate date_fin;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="consultation_id",nullable = false)
    private Consultation consultation;

}
