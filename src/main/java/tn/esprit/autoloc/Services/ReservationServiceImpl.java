package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.DTO.ReservationDto;
import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Repositories.IReservationRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservation {

    private final IReservationRepo reservationRepo;
    private final IReservationMapper reservationMapper;

    @Override
    public Reservation addReservation(Reservation reservation) {
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException("L'identifiant doit être absent à la création");
        }
        validate(reservation);
        return reservationRepo.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        Reservation existing = retrieveById(reservation.getIdReservation());
        existing.setDateDebut(reservation.getDateDebut());
        existing.setDateFin(reservation.getDateFin());
        existing.setStatut(reservation.getStatut());
        existing.setVehicule(reservation.getVehicule());
        existing.setClient(reservation.getClient());
        existing.setContrat(reservation.getContrat());
        validate(existing);
        return reservationRepo.save(existing);
    }

    private void validate(Reservation reservation) {
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne doit pas être antérieure à la date de début");
        }
    }

    @Override
    public void deleteReservation(Long id) {
        if (!reservationRepo.existsById(id)) {
            throw new ResourceNotFoundException("Réservation introuvable : " + id);
        }
        reservationRepo.deleteById(id);
    }

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepo.findAll();
    }

    @Override
    public Reservation retrieveById(Long id) {
        return reservationRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation introuvable : " + id));
    }

    @Override
    public ReservationDto retrieveReservationDtoById(Long id) {
        Reservation reservation = retrieveById(id);
        return reservationMapper.convertToDto(reservation);
    }

    @Override
    public ReservationDto addReservationDto(ReservationDto reservationDto) {
        Reservation reservation = reservationMapper.convertToEntity(reservationDto);
        validate(reservation);
        Reservation saved = reservationRepo.save(reservation);
        return reservationMapper.convertToDto(saved);
    }

    @Override
    public List<Reservation> findByDateDebutAfter(LocalDate date) {
        return reservationRepo.findByDateDebutAfter(date);
    }
}
