package com.gestion.rendezvous.repository;

import com.gestion.rendezvous.model.PlanninException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanninExceptionRepository extends JpaRepository<PlanninException,Long> {
}
