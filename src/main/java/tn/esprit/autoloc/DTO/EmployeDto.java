package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.Entities.RoleEmploye;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeDto {
    @NotBlank
    private String nom;
    @NotBlank
    private String prenom;
    @NotNull
    private RoleEmploye role;
}
