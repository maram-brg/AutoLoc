package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatutVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehiculeDto {
    @NotBlank
    private String immatriculation;
    @NotBlank
    private String marque;
    @NotBlank
    private String modele;
    @NotNull
    private CategorieVehicule categorie;
    @NotNull
    private BigDecimal tarifJournalier;
    @NotNull
    private StatutVehicule statut;
}
