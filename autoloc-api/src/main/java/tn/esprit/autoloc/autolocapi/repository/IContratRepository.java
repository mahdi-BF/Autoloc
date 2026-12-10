package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Contrat;

import java.time.LocalDate;
import java.util.List;
import java.math.BigDecimal;
import org.springframework.data.repository.query.Param;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    @Query("select c from Contrat c join fetch c.reservation r "
            + "where r.dateFin between :debut and :fin")
    List<Contrat> findContratsEcheanceEntre(
            @Param("debut") LocalDate debut,
            @Param("fin") LocalDate fin);

    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    interface ChiffreAffairesAgence {
        Long getIdAgence();
        String getNom();
        BigDecimal getChiffreAffaires();
    }

    @Query("select a.idAgence as idAgence, a.nom as nom, coalesce(sum(c.montantTotal), 0) as chiffreAffaires "
            + "from Contrat c join c.reservation r join r.vehicule v join v.agence a group by a.idAgence, a.nom")
    List<ChiffreAffairesAgence> chiffreAffairesParAgence();

    @Query("select c from Contrat c join fetch c.reservation r where r.dateFin between :debut and :fin")
    List<Contrat> findContratsEcheanceEntreHeures(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);
}
