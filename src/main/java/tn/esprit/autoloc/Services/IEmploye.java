package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.EmployeDto;
import tn.esprit.autoloc.Entities.Employe;

import java.util.List;

public interface IEmploye {
    Employe addEmploye(Employe employe);
    Employe updateEmploye(Employe employe);
    void deleteEmploye(Long id);
    List<Employe> retrieveEmployes();
    Employe retrieveById(Long id);
    EmployeDto retrieveEmployeDtoById(Long id);
    EmployeDto addEmployeDto(EmployeDto employeDto);
}
