package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.PaiementDto;
import tn.esprit.autoloc.Entities.Paiement;

import java.util.List;

public interface IPaiement {
    Paiement addPaiement(Paiement paiement);
    Paiement updatePaiement(Paiement paiement);
    void deletePaiement(Long id);
    public Paiement retrievePaiement(Long id);
    List<Paiement> retrieveAllPaiements();
    PaiementDto retrievePaiementDtoById(Long id);
    PaiementDto addPaiementDto(PaiementDto paiementDto);
}
