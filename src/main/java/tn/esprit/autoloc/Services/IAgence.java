package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.AgenceDto;
import tn.esprit.autoloc.Entities.Agence;

import java.util.List;

public interface IAgence {

    Agence addAgence(Agence agence);
    void deleteAgence(Long id);
    List<Agence> retrieveAgences();
    Agence retrieveById(Long id);
    Agence updateAgence(Agence agence);
    AgenceDto retrieveAgenceDtoById(Long id);
    AgenceDto addAgenceDto(AgenceDto agenceDto);
}
