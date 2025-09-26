package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString
public class PlanninException {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date_exception;
    private LocalTime heure_debut;
    private LocalTime heure_fin;
    private String motif;
    @OneToOne
    @JoinColumn(name = "medecin_id",nullable = false)
    private Medecin medecin;
}
