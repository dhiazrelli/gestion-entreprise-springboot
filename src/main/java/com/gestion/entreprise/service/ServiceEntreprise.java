package com.gestion.entreprise.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gestion.entreprise.entities.Entreprise;
import com.gestion.entreprise.repository.EntrepriseRepository;

@Service
public class ServiceEntreprise implements IServiceEntreprise {

    private final EntrepriseRepository entrepriseRepository;

    public ServiceEntreprise(EntrepriseRepository entrepriseRepository) {
        this.entrepriseRepository = entrepriseRepository;
    }

    @Override
    public Entreprise createEntreprise(Entreprise e) {
        Optional<Entreprise> existing = entrepriseRepository.findByNom(e.getNom());
        if (existing.isEmpty()) {
            return entrepriseRepository.save(e);
        }
        return null;
    }

    @Override
    public List<Entreprise> findAllEntreprises() {
        return entrepriseRepository.findAll();
    }

    @Override
    public Optional<Entreprise> findEntrepriseById(int id) {
        return entrepriseRepository.findById(id);
    }

    @Override
    public Entreprise partialUpdateEntreprise(int id, Entreprise updated) {
        Optional<Entreprise> opt = entrepriseRepository.findById(id);
        if (opt.isPresent()) {
            Entreprise e = opt.get();
            if (updated.getNom() != null) e.setNom(updated.getNom());
            if (updated.getVille() != null) e.setVille(updated.getVille());
            if (updated.getDomaineActivite() != null) e.setDomaineActivite(updated.getDomaineActivite());
            if (updated.getCapital() != null) e.setCapital(updated.getCapital());
            return entrepriseRepository.save(e);
        }
        return null;
    }

    @Override
    public List<Entreprise> findEntreprisesOrderedByVille() {
        return entrepriseRepository.findAllByOrderByVilleAsc();
    }

    @Override
    public List<Entreprise> findEntreprisesByCapitalMin(Double capital) {
        return entrepriseRepository.findByCapitalGreaterThanEqual(capital);
    }

    @Override
    public List<Entreprise> findEntreprisesByCapitalBetween(Double min, Double max) {
        return entrepriseRepository.findByCapitalBetween(min, max);
    }
}
