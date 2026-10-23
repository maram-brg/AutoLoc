package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Employe;

import java.util.List;

public interface IEmploye {
    Employe addEmploye(Employe employe);
    Employe updateEmploye(Employe employe);
    void deleteEmploye(long id);
    List<Employe> retrieveEmployes();
    Employe retrieveById(long id);
}
