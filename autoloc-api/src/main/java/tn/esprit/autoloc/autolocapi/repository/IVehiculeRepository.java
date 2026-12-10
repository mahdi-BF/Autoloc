package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

import java.util.Optional;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    Optional<Vehicule> findByImmatriculation(String immatriculation);

    @Query("select v from Vehicule v join v.agence a where lower(a.ville) = lower(:ville) "
            + "and v.categorie = :categorie and v.statut = tn.esprit.autoloc.autolocapi.domain.StatutVehicule.DISPONIBLE "
            + "and not exists (select r.idReservation from Reservation r where r.vehicule = v "
            + "and r.statut <> tn.esprit.autoloc.autolocapi.domain.StatutReservation.ANNULEE "
            + "and r.dateDebut <= :fin and r.dateFin >= :debut)")
    List<Vehicule> findDisponibles(@Param("ville") String ville, @Param("categorie") CategorieVehicule categorie,
                                   @Param("debut") LocalDate debut, @Param("fin") LocalDate fin);

}
