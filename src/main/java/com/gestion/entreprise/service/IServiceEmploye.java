package com.gestion.entreprise.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.gestion.entreprise.entities.Employe;

public interface IServiceEmploye {
    Employe createEmploye(Employe e);

    List<Employe> findAllEmployes();

    Optional<Employe> findEmployeById(int id);

    Employe partialUpdateEmploye(int id, Employe updated);

    List<Employe> findEmployesAvantQualificationDansEntrepriseEtVille(
            String qualification, String nomEntreprise, String ville);

    List<Employe> findEmployesParDomaineDepuisDate(String domaineActivite, LocalDate dateDebut);

    List<Employe> findEmployesParEntrepriseEtVille(String nomEntreprise, String ville);
}
