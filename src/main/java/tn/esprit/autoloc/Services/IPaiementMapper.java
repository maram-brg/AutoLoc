package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.PaiementDto;
import tn.esprit.autoloc.Entities.Paiement;

@Mapper(componentModel = "spring")
public interface IPaiementMapper {
    PaiementDto convertToDto(Paiement paiement);

    Paiement convertToEntity(PaiementDto paiementDto);
}
