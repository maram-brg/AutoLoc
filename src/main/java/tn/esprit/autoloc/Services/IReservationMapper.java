package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.DTO.ReservationDto;
import tn.esprit.autoloc.Entities.Reservation;

@Mapper(componentModel = "spring")
public interface IReservationMapper {
    ReservationDto convertToDto(Reservation reservation);

    Reservation convertToEntity(ReservationDto reservationDto);
}
