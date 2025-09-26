package com.gestion.rendezvous.repository;

import com.gestion.rendezvous.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsoltationRepository extends JpaRepository<Consultation,Long> {
}
