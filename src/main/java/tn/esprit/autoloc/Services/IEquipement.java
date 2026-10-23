package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Equipement;

import java.util.List;

public interface IEquipement {
    Equipement addEquipement(Equipement equipement);
    Equipement updateEquipement(Equipement equipement);
    Equipement deleteEquipement(long id);
    Equipement retrieveEquipement(long id);
    List<Equipement> retrieveAllEquipements();

}
