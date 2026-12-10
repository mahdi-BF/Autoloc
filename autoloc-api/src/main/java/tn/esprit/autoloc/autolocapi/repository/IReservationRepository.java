package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    Optional<Reservation> findByDateDebutAndDateFin(
            LocalDate dateDebut,
            LocalDate dateFin
    );

    List<Reservation> findByDateFinLessThanEqualAndStatutNot(
            LocalDate dateFin, StatutReservation statut);

    List<Reservation> findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
            Long clientId, Long vehiculeId, LocalDate debut, LocalDate fin);

    interface ClientReservationCount {
        Long getIdClient();
        String getNom();
        String getPrenom();
        Long getNombreReservations();
    }

    @Query("select c.idClient as idClient, c.nom as nom, c.prenom as prenom, count(r) as nombreReservations "
            + "from Client c join c.reservations r group by c.idClient, c.nom, c.prenom order by count(r) desc")
    List<ClientReservationCount> topClientsParReservations(org.springframework.data.domain.Pageable pageable);
}
