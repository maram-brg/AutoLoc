package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Repositories.IVehiculeRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehicule {

    private final IVehiculeRepo vehiculeRepo;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        if (vehicule.getIdVehicule() != 0) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(vehicule);
        return vehiculeRepo.save(vehicule);
    }

    @Override
    public void deleteVehicule(long id) {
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
    public Vehicule retrieveById(long id) {
        return vehiculeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + id));
    }
}
