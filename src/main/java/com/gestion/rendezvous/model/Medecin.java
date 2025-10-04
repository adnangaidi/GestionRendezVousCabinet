package com.gestion.rendezvous.model;


import jakarta.persistence.*;
import jakarta.persistence.OneToMany;
import lombok.*;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Medecin extends User{
    private String specialite;
    private Time dateDebut;
    private Time dateFin;
    @OneToMany(mappedBy = "medecin",cascade = CascadeType.ALL)
    private List<RendezVous> rendezVous=new ArrayList<>();
    @OneToOne(mappedBy = "medecin")
    private PlanninException exception;
    public Medecin(Long f,String nom, String prenom, String email,
                   String telephone, String adresse, String sexe,boolean active){
        super(null, nom, prenom, email, telephone, adresse, sexe,active);

    }

}
