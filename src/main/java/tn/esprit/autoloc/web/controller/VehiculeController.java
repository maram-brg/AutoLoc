package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.VehiculeDto;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehicule vehiculeService;

    @GetMapping
    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    public List<Vehicule> findAll() {
        return vehiculeService.retrieveAllVehicules();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public Vehicule findById(@Parameter(description = "Identifiant") @PathVariable long id) {
        return vehiculeService.retrieveById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Vehicule update(@Parameter(description = "Identifiant") @PathVariable long id,
                           @RequestBody Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public void deleteById(@Parameter(description = "Identifiant") @PathVariable long id) {
        vehiculeService.deleteVehicule(id);
    }

    @PostMapping("/addVehiculeDto")
    @Operation(summary = "Créer un véhicule à partir d'un DTO")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto addFromDto(@Valid @RequestBody VehiculeDto vehiculeDto) {
        return vehiculeService.addVehiculeDto(vehiculeDto);
    }

    @GetMapping("/marque")
    @Operation(summary = "Rechercher les véhicules par marque exacte (Scénario 1)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    public List<Vehicule> findByMarque(@Parameter(description = "Marque") @RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/marque-contient")
    @Operation(summary = "Rechercher les véhicules dont la marque contient une chaîne (Scénario 5)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    public List<Vehicule> findByMarqueContaining(@Parameter(description = "Chaîne contenue dans la marque") @RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    @GetMapping("/tarif-superieur")
    @Operation(summary = "Rechercher les véhicules avec un tarif supérieur à un seuil (Scénario 8)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    public List<Vehicule> findByTarifSuperieur(@Parameter(description = "Tarif minimal (par défaut 100)") @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.findByTarifSuperieur(tarif);
    }

    @GetMapping("/disponibles/marque")
    @Operation(summary = "Rechercher les véhicules disponibles d'une marque donnée (Scénario 11)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules disponibles correspondants")
    public List<Vehicule> findDisponiblesByMarque(@Parameter(description = "Marque") @RequestParam String marque) {
        return vehiculeService.findDisponiblesByMarque(marque);
    }

    @GetMapping("/disponibles/tri-tarif-asc")
    @Operation(summary = "Afficher les véhicules disponibles classés par tarif croissant (Scénario 17)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules disponibles triés par tarif croissant")
    public List<Vehicule> findDisponiblesOrderByTarifAsc() {
        return vehiculeService.findDisponiblesOrderByTarifAsc();
    }

    @GetMapping("/agence/{idAgence}")
    @Operation(summary= "Afficher les véhicules d'une agence donnée")
    @ApiResponse(responseCode = "200", description ="Liste des vehicules de l'agence")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) { return  vehiculeService.getVehiculesByAgence(idAgence); }

    @GetMapping("/count-by-agence")
    @Operation(summary = "Compter le nombre de véhicules par agence")
    @ApiResponse(responseCode = "200", description="Nombre de véhicules par agence")
    public List<Object[]> countVehiculesByAgence() { return   vehiculeService.countVehiculesByAgence(); }

}

