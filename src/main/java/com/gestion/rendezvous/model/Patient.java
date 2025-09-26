package com.gestion.rendezvous.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Entity
@NoArgsConstructor @Getter @Setter @ToString(callSuper = true)
public class Patient extends User {
    @Column(unique = true, nullable = false)
    private String num_patient;
    private Date dateNaissance;
    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL)
   private List<RendezVous> rendezVous=new ArrayList<>();

    public Patient(String nom, String prenom, String email,
                   String telephone, String adresse, String sexe, boolean active,Date dateNaissance) {
        super(null, nom, prenom, email, telephone, adresse, sexe,active);
        this.dateNaissance = dateNaissance;
    }
}
