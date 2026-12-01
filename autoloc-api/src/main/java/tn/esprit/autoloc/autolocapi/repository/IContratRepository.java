package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Contrat;

import java.time.LocalDate;
import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    @Query("select c from Contrat c join fetch c.reservation r "
            + "where r.dateFin between :debut and :fin")
    List<Contrat> findContratsEcheanceEntre(
            @Param("debut") LocalDate debut,
            @Param("fin") LocalDate fin);
}
