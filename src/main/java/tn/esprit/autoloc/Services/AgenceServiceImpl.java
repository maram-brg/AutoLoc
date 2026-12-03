package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.AgenceDto;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Repositories.IAgenceRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgence {

    private final IAgenceRepo agenceRepo;
    private final IAgenceMapper agenceMapper;

    @Override
    public Agence addAgence(Agence agence) {
        if (agence.getId() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(agence);
        return agenceRepo.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        if (!agenceRepo.existsById(id)) {
            throw new ResourceNotFoundException("Agence introuvable : " + id);
        }
        agenceRepo.deleteById(id);
    }

    @Override
    public List<Agence> retrieveAgences() {
        return agenceRepo.findAll();
    }

    @Override
    public Agence retrieveById(Long id) {
        return agenceRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + id));
    }

    @Override
    public Agence updateAgence(Agence agence) {
        Agence existing = retrieveById(agence.getId());
        existing.setNom(agence.getNom());
        existing.setVille(agence.getVille());
        existing.setAdresse(agence.getAdresse());
        existing.setTelephone(agence.getTelephone());
        validate(existing);
        return agenceRepo.save(existing);
    }

    private void validate(Agence agence) {
        if (isBlank(agence.getNom()) || isBlank(agence.getVille())
                || isBlank(agence.getAdresse()) || isBlank(agence.getTelephone())) {
            throw new IllegalArgumentException("Les champs nom, ville, adresse et téléphone sont obligatoires");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    @Override
    public AgenceDto retrieveAgenceDtoById(Long id) {
        Agence agence = retrieveById(id);
        return agenceMapper.convertToDto(agence);
    }

    @Override
    public AgenceDto addAgenceDto(AgenceDto agenceDto) {
        Agence agence = agenceMapper.convertToEntity(agenceDto);
        validate(agence);
        Agence saved = agenceRepo.save(agence);
        return agenceMapper.convertToDto(saved);
    }
}
