package tn.esprit.autoloc.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AgenceDto {
    @NotBlank
    private String nom;
    @NotBlank
    private String ville;
    @NotBlank
    private String adresse;
    @NotBlank
    private String telephone;
}
