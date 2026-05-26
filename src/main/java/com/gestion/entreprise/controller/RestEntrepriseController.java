package com.gestion.entreprise.controller;

import java.util.List;
import java.util.Optional;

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

import com.gestion.entreprise.entities.Entreprise;
import com.gestion.entreprise.service.IServiceEntreprise;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/entreprises")
public class RestEntrepriseController {

    private final IServiceEntreprise iServiceEntreprise;

    public RestEntrepriseController(IServiceEntreprise iServiceEntreprise) {
        this.iServiceEntreprise = iServiceEntreprise;
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Entreprise creee avec succes"),
            @ApiResponse(responseCode = "409", description = "Une entreprise avec ce nom existe deja")
    })
    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody Entreprise entreprise) {
        Entreprise created = iServiceEntreprise.createEntreprise(entreprise);
        if (created != null) {
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Une entreprise avec ce nom existe deja", HttpStatus.CONFLICT);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des entreprises retournee")
    })
    @GetMapping("")
    public ResponseEntity<List<Entreprise>> getAll() {
        return new ResponseEntity<>(iServiceEntreprise.findAllEntreprises(), HttpStatus.OK);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des entreprises ordonnees par ville")
    })
    @GetMapping("/ordered-by-ville")
    public ResponseEntity<List<Entreprise>> getAllOrderedByVille() {
        return new ResponseEntity<>(iServiceEntreprise.findEntreprisesOrderedByVille(), HttpStatus.OK);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "302", description = "Entreprise trouvee"),
            @ApiResponse(responseCode = "404", description = "Entreprise non trouvee")
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Optional<Entreprise> entreprise = iServiceEntreprise.findEntrepriseById(id);
        if (entreprise.isPresent()) {
            return new ResponseEntity<>(entreprise.get(), HttpStatus.FOUND);
        }
        return new ResponseEntity<>("Entreprise non trouvee", HttpStatus.NOT_FOUND);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Entreprise modifiee avec succes"),
            @ApiResponse(responseCode = "404", description = "Entreprise non trouvee")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<?> partialUpdate(@PathVariable int id, @RequestBody Entreprise entreprise) {
        Entreprise updated = iServiceEntreprise.partialUpdateEntreprise(id, entreprise);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>("Entreprise non trouvee", HttpStatus.NOT_FOUND);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des entreprises ayant un capital >= valeur")
    })
    @GetMapping("/capital-min")
    public ResponseEntity<List<Entreprise>> findByCapitalMin(@RequestParam Double capital) {
        return new ResponseEntity<>(
                iServiceEntreprise.findEntreprisesByCapitalMin(capital), HttpStatus.OK);
    }

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste des entreprises ayant un capital entre min et max")
    })
    @GetMapping("/capital-between")
    public ResponseEntity<List<Entreprise>> findByCapitalBetween(
            @RequestParam Double min, @RequestParam Double max) {
        return new ResponseEntity<>(
                iServiceEntreprise.findEntreprisesByCapitalBetween(min, max), HttpStatus.OK);
    }
}
