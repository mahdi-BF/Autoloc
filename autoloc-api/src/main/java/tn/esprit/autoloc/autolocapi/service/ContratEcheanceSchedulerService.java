package tn.esprit.autoloc.autolocapi.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContratEcheanceSchedulerService {

    private final IContratRepository contratRepository;

    /** Chaque jour à 7 h, repère les contrats dont la réservation arrive à échéance sous 48 h. */
    @Scheduled(cron = "0 0 7 * * *", zone = "Europe/Paris")
    public void identifierContratsArrivantAEcheance() {
        LocalDate aujourdHui = LocalDate.now();
        List<Contrat> contrats = contratRepository.findContratsEcheanceEntre(
                aujourdHui, aujourdHui.plusDays(2));

        contrats.forEach(contrat -> log.info(
                "Contrat {} arrive à échéance le {} (réservation {})",
                contrat.getIdContrat(),
                contrat.getReservation().getDateFin(),
                contrat.getReservation().getIdReservation()));
    }
}
