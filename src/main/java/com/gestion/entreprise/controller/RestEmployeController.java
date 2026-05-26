package com.gestion.entreprise.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gestion.entreprise.entities.Employe;
import com.gestion.entreprise.service.IServiceEmploye;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/employes")
public class RestEmployeController {

    private final IServiceEmploye iServiceEmploye;

    public RestEmployeController(IServiceEmploye iServiceEmploye) {
        this.iServiceEmploye = iServiceEmploye;
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Employe ajoute avec succes")
    })
    @PostMapping("/add")
    public ResponseEntity<Employe> add(@RequestBody Employe employe) {
        return new ResponseEntity<>(iServiceEmploye.createEmploye(employe), HttpStatus.CREATED);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des employes retournee")
    })
    @GetMapping("")
    public ResponseEntity<List<Employe>> getAll() {
        return new ResponseEntity<>(iServiceEmploye.findAllEmployes(), HttpStatus.OK);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employe modifie avec succes"),
            @ApiResponse(responseCode = "404", description = "Employe non trouve")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<?> partialUpdate(@PathVariable int id, @RequestBody Employe employe) {
        Employe updated = iServiceEmploye.partialUpdateEmploye(id, employe);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>("Employe non trouve", HttpStatus.NOT_FOUND);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des employes filtres par qualification, entreprise et ville")
    })
    @GetMapping("/recherche-qualification")
    public ResponseEntity<List<Employe>> rechercheParQualification(
            @RequestParam String qualification,
            @RequestParam String nomEntreprise,
            @RequestParam String ville) {
        return new ResponseEntity<>(
                iServiceEmploye.findEmployesAvantQualificationDansEntrepriseEtVille(
                        qualification, nomEntreprise, ville),
                HttpStatus.OK);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des employes par domaine d'activite depuis une date")
    })
    @GetMapping("/recherche-domaine")
    public ResponseEntity<List<Employe>> rechercheParDomaine(
            @RequestParam String domaine,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut) {
        return new ResponseEntity<>(
                iServiceEmploye.findEmployesParDomaineDepuisDate(domaine, dateDebut),
                HttpStatus.OK);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des employes par entreprise et ville")
    })
    @GetMapping("/recherche-entreprise-ville")
    public ResponseEntity<List<Employe>> rechercheParEntrepriseEtVille(
            @RequestParam String nomEntreprise,
            @RequestParam String ville) {
        return new ResponseEntity<>(
                iServiceEmploye.findEmployesParEntrepriseEtVille(nomEntreprise, ville),
                HttpStatus.OK);
    }
}
