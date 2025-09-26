package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;


@MappedSuperclass
@AllArgsConstructor @NoArgsConstructor @Getter @Setter @ToString
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String adresse;
    private String sexe;
    private boolean active;


}
