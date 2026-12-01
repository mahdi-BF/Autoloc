package tn.esprit.autoloc.autolocapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    /** Chaque jour à 1 h, clôture les locations échues et libère les véhicules concernés. */
    @Scheduled(cron = "0 0 1 * * *", zone = "Europe/Paris")
    @Transactional
    public void terminerLocationsEtLibererVehicules() {
        List<Reservation> reservations = reservationRepository
                .findByDateFinLessThanEqualAndStatutNot(
                        LocalDate.now(), StatutReservation.ANNULEE);

        for (Reservation reservation : reservations) {
            reservation.setStatut(StatutReservation.TERMINEE);
            if (reservation.getVehicule() != null
                    && reservation.getVehicule().getStatut() == StatutVehicule.LOUE) {
                reservation.getVehicule().setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(reservation.getVehicule());
            }
        }
        reservationRepository.saveAll(reservations);
    }
}
