package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.ContratDto;
import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.Repositories.IContratRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContrat {

    private final IContratRepo contratRepo;
    private final IContratMapper contratMapper;

    @Override
    public Contrat addContrat(Contrat contrat) {
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(contrat);
        if (contrat.getPaiements() != null) {
            for (Paiement paiement : contrat.getPaiements()) {
                paiement.setContrat(contrat);
            }
        }
        return contratRepo.save(contrat);
    }

    @Override
    public Contrat updateContrat(Contrat contrat) {
        Contrat existing = retrieveById(contrat.getIdContrat());
        existing.setDateSignature(contrat.getDateSignature());
        existing.setMontantTotal(contrat.getMontantTotal());
        existing.setValide(contrat.isValide());
        validate(existing);
        return contratRepo.save(existing);
    }

    private void validate(Contrat contrat) {
        if (contrat.getMontantTotal() != null && contrat.getMontantTotal().signum() < 0) {
            throw new IllegalArgumentException("Le montant total ne doit pas être négatif");
        }
    }

    @Override
    public void deleteContrat(Long id) {
        if (!contratRepo.existsById(id)) {
            throw new ResourceNotFoundException("Contrat introuvable : " + id);
        }
        contratRepo.deleteById(id);
    }

    @Override
    public List<Contrat> retrieveContrats() {
        return contratRepo.findAll();
    }

    @Override
    public Contrat retrieveById(Long id) {
        return contratRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat introuvable : " + id));
    }

    @Override
    public Contrat retrieveByName(String name) {
        return null;
    }

    @Override
    public List<Contrat> retrieveAllContrats() {
        return contratRepo.findAll();
    }

    @Override
    public ContratDto retrieveContratDtoById(Long id) {
        Contrat contrat = retrieveById(id);
        return contratMapper.convertToDto(contrat);
    }

    @Override
    public ContratDto addContratDto(ContratDto contratDto) {
        Contrat contrat = contratMapper.convertToEntity(contratDto);
        validate(contrat);
        Contrat saved = contratRepo.save(contrat);
        return contratMapper.convertToDto(saved);
    }
}
