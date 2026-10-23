package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Reservation;
import tn.esprit.autoloc.Repositories.IReservationRepo;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservation {

    private final IReservationRepo reservationRepo;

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
    public void deleteReservation(long id) {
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
    public Reservation retrieveById(long id) {
        return reservationRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Réservation introuvable : " + id));
    }
}
