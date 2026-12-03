package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.Entities.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaiementDto {
    @NotNull
    private BigDecimal montant;
    @NotNull
    private LocalDate datePaiement;
    @NotNull
    private ModePaiement modePaiement;
}
