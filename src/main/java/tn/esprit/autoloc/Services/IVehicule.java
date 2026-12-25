package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.VehiculeDto;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehicule {
    Vehicule addVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    List<Vehicule> retrieveAllVehicules();
    Vehicule retrieveById(Long id);
    VehiculeDto retrieveVehiculeDtoById(Long id);
    VehiculeDto addVehiculeDto(VehiculeDto vehiculeDto);
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByTarifSuperieur(BigDecimal tarif);
    List<Vehicule> findDisponiblesByMarque(String marque);
    List<Vehicule> findDisponiblesOrderByTarifAsc();

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();

}
