package com.gestion.entreprise.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gestion.entreprise.entities.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {

    List<Employe> findByQualificationLessThanAndEntreprise_NomAndEntreprise_Ville(
            String qualification, String nomEntreprise, String ville);

    List<Employe> findByEntreprise_DomaineActiviteAndDateRecrutementGreaterThanEqual(
            String domaineActivite, LocalDate dateDebut);

    List<Employe> findByEntreprise_NomAndEntreprise_Ville(String nomEntreprise, String ville);
}
