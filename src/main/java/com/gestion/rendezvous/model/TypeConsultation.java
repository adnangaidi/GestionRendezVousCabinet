package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString
public class TypeConsultation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom_type;
    private int duree;
    private String description;
    @OneToOne
    @JoinColumn(name = "prix_id", nullable = false)
    private Tarif tarif;
}
