package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Repositories.IEquipementRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipement {

    private final IEquipementRepo equipementRepo;

    @Override
    public Equipement addEquipement(Equipement equipement) {
        if (equipement.getId() != 0) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(equipement);
        return equipementRepo.save(equipement);
    }

    @Override
    public Equipement updateEquipement(Equipement equipement) {
        Equipement existing = retrieveEquipement(equipement.getId());
        existing.setLibelle(equipement.getLibelle());
        validate(existing);
        return equipementRepo.save(existing);
    }

    private void validate(Equipement equipement) {
        if (equipement.getLibelle() == null || equipement.getLibelle().isBlank()) {
            throw new IllegalArgumentException("Le libellé est obligatoire");
        }
    }

    @Override
    public Equipement deleteEquipement(long id) {
        Equipement existing = retrieveEquipement(id);
        equipementRepo.deleteById(id);
        return existing;
    }

    @Override
    public Equipement retrieveEquipement(long id) {
        return equipementRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Équipement introuvable : " + id));
    }

    @Override
    public List<Equipement> retrieveAllEquipements() {
        return equipementRepo.findAll();
    }
}
