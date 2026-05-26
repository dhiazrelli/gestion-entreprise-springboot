package com.gestion.entreprise.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gestion.entreprise.entities.Entreprise;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Integer> {

    Optional<Entreprise> findByNom(String nom);

    List<Entreprise> findByCapitalGreaterThanEqual(Double capital);

    List<Entreprise> findByCapitalBetween(Double min, Double max);

    List<Entreprise> findAllByOrderByVilleAsc();
}
