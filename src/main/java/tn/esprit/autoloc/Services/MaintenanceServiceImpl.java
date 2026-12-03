package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.MaintenanceDto;
import tn.esprit.autoloc.Entities.Maintenance;
import tn.esprit.autoloc.Repositories.IMaintenanceRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenance {

    private final IMaintenanceRepo maintenanceRepo;
    private final IMaintenanceMapper maintenanceMapper;

    @Override
    public Maintenance addMaintenance(Maintenance maintenance) {
        if (maintenance.getIdMaintenance() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(maintenance);
        return maintenanceRepo.save(maintenance);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance maintenance) {
        Maintenance existing = getMaintenanceById(maintenance.getIdMaintenance());
        existing.setDateDebut(maintenance.getDateDebut());
        existing.setDateFin(maintenance.getDateFin());
        existing.setDescription(maintenance.getDescription());
        existing.setVehicule(maintenance.getVehicule());
        validate(existing);
        return maintenanceRepo.save(existing);
    }

    private void validate(Maintenance maintenance) {
        if (maintenance.getDateDebut() != null && maintenance.getDateFin() != null
                && maintenance.getDateFin().isBefore(maintenance.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne doit pas être antérieure à la date de début");
        }
    }

    @Override
    public void deleteMaintenance(Long id) {
        if (!maintenanceRepo.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance introuvable : " + id);
        }
        maintenanceRepo.deleteById(id);
    }

    @Override
    public List<Maintenance> getAllMaintenance() {
        return maintenanceRepo.findAll();
    }

    @Override
    public Maintenance getMaintenanceById(Long id) {
        return maintenanceRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance introuvable : " + id));
    }

    @Override
    public MaintenanceDto retrieveMaintenanceDtoById(Long id) {
        Maintenance maintenance = getMaintenanceById(id);
        return maintenanceMapper.convertToDto(maintenance);
    }

    @Override
    public MaintenanceDto addMaintenanceDto(MaintenanceDto maintenanceDto) {
        Maintenance maintenance = maintenanceMapper.convertToEntity(maintenanceDto);
        validate(maintenance);
        Maintenance saved = maintenanceRepo.save(maintenance);
        return maintenanceMapper.convertToDto(saved);
    }
}
