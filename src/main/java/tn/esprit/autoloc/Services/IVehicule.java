package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Vehicule;

import java.util.List;

public interface IVehicule {
    Vehicule addVehicule(Vehicule vehicule);
    void deleteVehicule(long id);
    Vehicule updateVehicule(Vehicule vehicule);
    List<Vehicule> retrieveAllVehicules();
    Vehicule retrieveById(long id);

}
