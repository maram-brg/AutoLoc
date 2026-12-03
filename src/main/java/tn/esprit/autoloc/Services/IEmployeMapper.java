package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.EmployeDto;
import tn.esprit.autoloc.Entities.Employe;

@Mapper(componentModel = "spring")
public interface IEmployeMapper {
    EmployeDto convertToDto(Employe employe);

    Employe convertToEntity(EmployeDto employeDto);
}
