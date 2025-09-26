package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @ToString
public class Consultation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate consultationDate;
    private String motif;
    private String conseils;
    private Date prochaine_visite;
    @OneToOne
    @JoinColumn(name = "rdv_id",nullable = false)
    private RendezVous rendezVous;
    @OneToMany(mappedBy = "consultation",cascade = CascadeType.ALL)
    private List<Prescription> prescription=new ArrayList<>();
}
