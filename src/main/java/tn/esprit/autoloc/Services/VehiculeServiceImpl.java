package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.VehiculeDto;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.IVehiculeRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehicule {

    private final IVehiculeRepo vehiculeRepo;
    private final IVehiculeMapper vehiculeMapper;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(vehicule);
        return vehiculeRepo.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        if (!vehiculeRepo.existsById(id)) {
            throw new ResourceNotFoundException("Véhicule introuvable : " + id);
        }
        vehiculeRepo.deleteById(id);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        Vehicule existing = retrieveById(vehicule.getIdVehicule());
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        existing.setAgence(vehicule.getAgence());
        existing.setEquipements(vehicule.getEquipements());
        validate(existing);
        return vehiculeRepo.save(existing);
    }

    private void validate(Vehicule vehicule) {
        if (vehicule.getTarifJournalier() != null && vehicule.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne doit pas être négatif");
        }
    }

    @Override
    public List<Vehicule> retrieveAllVehicules() {
        return vehiculeRepo.findAll();
    }

    @Override
    public Vehicule retrieveById(Long id) {
        return vehiculeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + id));
    }

    @Override
    public VehiculeDto retrieveVehiculeDtoById(Long id) {
        Vehicule vehicule = retrieveById(id);
        return vehiculeMapper.convertToDto(vehicule);
    }

    @Override
    public VehiculeDto addVehiculeDto(VehiculeDto vehiculeDto) {
        Vehicule vehicule = vehiculeMapper.convertToEntity(vehiculeDto);
        validate(vehicule);
        Vehicule saved = vehiculeRepo.save(vehicule);
        return vehiculeMapper.convertToDto(saved);
    }

    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepo.findByMarque(marque);
    }

    @Override
    public List<Vehicule> findByMarqueContaining(String marque) {
        return vehiculeRepo.findByMarqueContaining(marque);
    }

    @Override
    public List<Vehicule> findByTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> findDisponiblesByMarque(String marque) {
        return vehiculeRepo.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findDisponiblesOrderByTarifAsc() {
        return vehiculeRepo.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepo.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepo.countVehiculesByAgence();
    }


}
