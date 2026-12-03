package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.EquipementDto;
import tn.esprit.autoloc.Entities.Equipement;

import java.util.List;

public interface IEquipement {
    Equipement addEquipement(Equipement equipement);
    Equipement updateEquipement(Equipement equipement);
    Equipement deleteEquipement(Long id);
    Equipement retrieveEquipement(Long id);
    List<Equipement> retrieveAllEquipements();
    EquipementDto retrieveEquipementDtoById(Long id);
    EquipementDto addEquipementDto(EquipementDto equipementDto);

}
