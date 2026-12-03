package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.ContratDto;
import tn.esprit.autoloc.Entities.Contrat;

@Mapper(componentModel = "spring")
public interface IContratMapper {
    ContratDto convertToDto(Contrat contrat);

    Contrat convertToEntity(ContratDto contratDto);
}
