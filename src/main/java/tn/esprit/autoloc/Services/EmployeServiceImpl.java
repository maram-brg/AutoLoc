package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.EmployeDto;
import tn.esprit.autoloc.Entities.Employe;
import tn.esprit.autoloc.Repositories.IEmployeRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmploye {

    private final IEmployeRepo employeRepo;
    private final IEmployeMapper employeMapper;

    @Override
    public Employe addEmploye(Employe employe) {
        if (employe.getIdEmploye() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        return employeRepo.save(employe);
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        Employe existing = retrieveById(employe.getIdEmploye());
        existing.setNom(employe.getNom());
        existing.setPrenom(employe.getPrenom());
        existing.setRole(employe.getRole());
        existing.setAgence(employe.getAgence());
        return employeRepo.save(existing);
    }

    @Override
    public void deleteEmploye(Long id) {
        if (!employeRepo.existsById(id)) {
            throw new ResourceNotFoundException("Employé introuvable : " + id);
        }
        employeRepo.deleteById(id);
    }

    @Override
    public List<Employe> retrieveEmployes() {
        return employeRepo.findAll();
    }

    @Override
    public Employe retrieveById(Long id) {
        return employeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé introuvable : " + id));
    }

    @Override
    public EmployeDto retrieveEmployeDtoById(Long id) {
        Employe employe = retrieveById(id);
        return employeMapper.convertToDto(employe);
    }

    @Override
    public EmployeDto addEmployeDto(EmployeDto employeDto) {
        Employe employe = employeMapper.convertToEntity(employeDto);
        Employe saved = employeRepo.save(employe);
        return employeMapper.convertToDto(saved);
    }
}
