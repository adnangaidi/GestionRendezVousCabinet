package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor @Getter @Setter @ToString
public class Tarif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double prix;
    @OneToOne(mappedBy ="tarif" ,cascade=CascadeType.ALL)
    private TypeConsultation typeConsultation;


}
