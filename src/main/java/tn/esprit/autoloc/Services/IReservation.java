package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ReservationDto;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservation {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Long id);
    List<Reservation> retrieveAllReservations();
    Reservation retrieveById(Long id);
    ReservationDto retrieveReservationDtoById(Long id);
    ReservationDto addReservationDto(ReservationDto reservationDto);
    List<Reservation> findByDateDebutAfter(LocalDate date);

}
