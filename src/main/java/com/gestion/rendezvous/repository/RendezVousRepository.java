package com.gestion.rendezvous.repository;

import com.gestion.rendezvous.model.Medecin;
import com.gestion.rendezvous.model.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    List<RendezVous> findByMedecin(Medecin medecin);
}
