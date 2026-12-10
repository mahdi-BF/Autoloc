package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);
}
