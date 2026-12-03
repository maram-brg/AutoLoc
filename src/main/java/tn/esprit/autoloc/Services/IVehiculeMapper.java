package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.VehiculeDto;
import tn.esprit.autoloc.Entities.Vehicule;

@Mapper(componentModel = "spring")
public interface IVehiculeMapper {
    VehiculeDto convertToDto(Vehicule vehicule);

    Vehicule convertToEntity(VehiculeDto vehiculeDto);
}
