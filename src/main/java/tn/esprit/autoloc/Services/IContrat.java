package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Contrat;

import java.util.List;

public interface IContrat {
    Contrat addContrat(Contrat contrat);
    Contrat updateContrat(Contrat contrat);
    void deleteContrat(long id);
    List<Contrat> retrieveContrats();
    Contrat retrieveById(long id);
    Contrat retrieveByName(String name);
    List<Contrat> retrieveAllContrats();

}
