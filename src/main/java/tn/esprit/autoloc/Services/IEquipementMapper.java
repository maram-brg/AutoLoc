package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.EquipementDto;
import tn.esprit.autoloc.Entities.Equipement;

@Mapper(componentModel = "spring")
public interface IEquipementMapper {
    EquipementDto convertToDto(Equipement equipement);

    Equipement convertToEntity(EquipementDto equipementDto);
}
