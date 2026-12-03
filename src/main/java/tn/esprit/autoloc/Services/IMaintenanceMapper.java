package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.MaintenanceDto;
import tn.esprit.autoloc.Entities.Maintenance;

@Mapper(componentModel = "spring")
public interface IMaintenanceMapper {
    MaintenanceDto convertToDto(Maintenance maintenance);

    Maintenance convertToEntity(MaintenanceDto maintenanceDto);
}
