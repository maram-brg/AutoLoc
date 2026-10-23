package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Paiement;

import java.util.List;

public interface IPaiement {
    Paiement addPaiement(Paiement paiement);
    Paiement updatePaiement(Paiement paiement);
    void deletePaiement(long id);
    public Paiement retrievePaiement(long id);
    List<Paiement> retrieveAllPaiements();
}
