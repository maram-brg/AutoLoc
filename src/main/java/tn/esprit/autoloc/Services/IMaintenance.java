package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.MaintenanceDto;
import tn.esprit.autoloc.Entities.Maintenance;

import java.util.List;

public interface IMaintenance {
    Maintenance addMaintenance(Maintenance maintenance);
    Maintenance updateMaintenance(Maintenance maintenance);
    void deleteMaintenance(Long id);
    List<Maintenance> getAllMaintenance();
    Maintenance getMaintenanceById(Long id);
    MaintenanceDto retrieveMaintenanceDtoById(Long id);
    MaintenanceDto addMaintenanceDto(MaintenanceDto maintenanceDto);
}
