package com.gestion.rendezvous.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import  com.gestion.rendezvous.model.Patient;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long>{
}
