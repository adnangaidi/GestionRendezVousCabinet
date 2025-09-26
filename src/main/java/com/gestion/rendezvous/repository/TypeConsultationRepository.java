package com.gestion.rendezvous.repository;

import com.gestion.rendezvous.model.TypeConsultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeConsultationRepository extends JpaRepository<TypeConsultation,Long> {
}
