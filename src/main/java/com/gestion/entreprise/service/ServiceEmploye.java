package com.gestion.entreprise.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gestion.entreprise.entities.Employe;
import com.gestion.entreprise.repository.EmployeRepository;

@Service
public class ServiceEmploye implements IServiceEmploye {

    private final EmployeRepository employeRepository;

    public ServiceEmploye(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @Override
    public Employe createEmploye(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public List<Employe> findAllEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public Optional<Employe> findEmployeById(int id) {
        return employeRepository.findById(id);
    }

    @Override
    public Employe partialUpdateEmploye(int id, Employe updated) {
        Optional<Employe> opt = employeRepository.findById(id);
        if (opt.isPresent()) {
            Employe e = opt.get();
            if (updated.getNom() != null) e.setNom(updated.getNom());
            if (updated.getPrenom() != null) e.setPrenom(updated.getPrenom());
            if (updated.getQualification() != null) e.setQualification(updated.getQualification());
            if (updated.getDateRecrutement() != null) e.setDateRecrutement(updated.getDateRecrutement());
            if (updated.getEntreprise() != null) e.setEntreprise(updated.getEntreprise());
            return employeRepository.save(e);
        }
        return null;
    }

    @Override
    public List<Employe> findEmployesAvantQualificationDansEntrepriseEtVille(
            String qualification, String nomEntreprise, String ville) {
        return employeRepository
                .findByQualificationLessThanAndEntreprise_NomAndEntreprise_Ville(
                        qualification, nomEntreprise, ville);
    }

    @Override
    public List<Employe> findEmployesParDomaineDepuisDate(String domaineActivite, LocalDate dateDebut) {
        return employeRepository
                .findByEntreprise_DomaineActiviteAndDateRecrutementGreaterThanEqual(
                        domaineActivite, dateDebut);
    }

    @Override
    public List<Employe> findEmployesParEntrepriseEtVille(String nomEntreprise, String ville) {
        return employeRepository.findByEntreprise_NomAndEntreprise_Ville(nomEntreprise, ville);
    }
}
