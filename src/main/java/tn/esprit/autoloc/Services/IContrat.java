package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ContratDto;
import tn.esprit.autoloc.Entities.Contrat;

import java.util.List;

public interface IContrat {
    Contrat addContrat(Contrat contrat);
    Contrat updateContrat(Contrat contrat);
    void deleteContrat(Long id);
    List<Contrat> retrieveContrats();
    Contrat retrieveById(Long id);
    Contrat retrieveByName(String name);
    List<Contrat> retrieveAllContrats();
    ContratDto retrieveContratDtoById(Long id);
    ContratDto addContratDto(ContratDto contratDto);

}
