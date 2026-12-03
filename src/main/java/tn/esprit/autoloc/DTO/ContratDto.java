package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContratDto {
    @NotNull
    private LocalDate dateSignature;
    @NotNull
    private BigDecimal montantTotal;
    private boolean valide;
}
