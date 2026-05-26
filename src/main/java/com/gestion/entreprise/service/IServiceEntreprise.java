package com.gestion.entreprise.service;

import java.util.List;
import java.util.Optional;

import com.gestion.entreprise.entities.Entreprise;

public interface IServiceEntreprise {
    Entreprise createEntreprise(Entreprise e);

    List<Entreprise> findAllEntreprises();

    Optional<Entreprise> findEntrepriseById(int id);

    Entreprise partialUpdateEntreprise(int id, Entreprise updated);

    List<Entreprise> findEntreprisesOrderedByVille();

    List<Entreprise> findEntreprisesByCapitalMin(Double capital);

    List<Entreprise> findEntreprisesByCapitalBetween(Double min, Double max);
}
