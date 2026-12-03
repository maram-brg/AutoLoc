package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.PaiementDto;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.Repositories.IPaiementRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiement {

    private final IPaiementRepo paiementRepo;
    private final IPaiementMapper paiementMapper;

    @Override
    public Paiement addPaiement(Paiement paiement) {
        if (paiement.getIdPaiement() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        return paiementRepo.save(paiement);
    }

    @Override
    public Paiement updatePaiement(Paiement paiement) {
        Paiement existing = retrievePaiement(paiement.getIdPaiement());
        existing.setMontant(paiement.getMontant());
        existing.setDatePaiement(paiement.getDatePaiement());
        existing.setModePaiement(paiement.getModePaiement());
        existing.setContrat(paiement.getContrat());
        return paiementRepo.save(existing);
    }

    @Override
    public void deletePaiement(Long id) {
        if (!paiementRepo.existsById(id)) {
            throw new ResourceNotFoundException("Paiement introuvable : " + id);
        }
        paiementRepo.deleteById(id);
    }

    @Override
    public Paiement retrievePaiement(Long id) {
        return paiementRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement introuvable : " + id));
    }

    @Override
    public List<Paiement> retrieveAllPaiements() {
        return paiementRepo.findAll();
    }

    @Override
    public PaiementDto retrievePaiementDtoById(Long id) {
        Paiement paiement = retrievePaiement(id);
        return paiementMapper.convertToDto(paiement);
    }

    @Override
    public PaiementDto addPaiementDto(PaiementDto paiementDto) {
        Paiement paiement = paiementMapper.convertToEntity(paiementDto);
        Paiement saved = paiementRepo.save(paiement);
        return paiementMapper.convertToDto(saved);
    }
}
