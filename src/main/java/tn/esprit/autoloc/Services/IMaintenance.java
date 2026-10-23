package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Maintenance;

import java.util.List;

public interface IMaintenance {
    Maintenance addMaintenance(Maintenance maintenance);
    Maintenance updateMaintenance(Maintenance maintenance);
    void deleteMaintenance(long id);
    List<Maintenance> getAllMaintenance();
    Maintenance getMaintenanceById(long id);
}
