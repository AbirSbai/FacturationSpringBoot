package com.example.arimayi.repositories;

import com.example.arimayi.entities.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface FactureRepository extends JpaRepository<Facture,Long> {

    List<Facture> findByClientNomContainsIgnoreCase(String nom);

    List<Facture> findByDate(LocalDate date);

    List<Facture> findByClientNomContainsIgnoreCaseAndDate(String nom, LocalDate date);
}
