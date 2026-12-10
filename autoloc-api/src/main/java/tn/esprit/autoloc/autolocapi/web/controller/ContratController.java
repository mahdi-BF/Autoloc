package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.autolocapi.service.IContratService;
import tn.esprit.autoloc.autolocapi.mapper.ContratMapper;

import jakarta.validation.Valid;
import java.time.LocalDate;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDTO;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestParam;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

@Tag(name = "Contrats", description = "Gestion des contrats de location")
@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;
    private final ContratMapper apiMapper;
    private final IContratRepository contratRepository;

    @GetMapping("/recherche/chiffre-affaires-par-agence")
    public List<IContratRepository.ChiffreAffairesAgence> chiffreAffairesParAgence() {
        return contratRepository.chiffreAffairesParAgence();
    }

    @GetMapping("/recherche/echeance")
    public List<ContratDTO> echeanceSousNHeures(@RequestParam long heures) {
        if (heures < 0) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Le nombre d'heures doit être positif");
        }
        LocalDate debut = LocalDate.now();
        LocalDate fin = debut.plusDays((heures + 23) / 24);
        return contratRepository.findContratsEcheanceEntreHeures(debut, fin)
                .stream().map(apiMapper::toDto).toList();
    }

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats")
    @GetMapping
    public List<ContratDTO> findAll() {
        return contratService.findAll().stream().map(apiMapper::toDto).toList();
    }

    @Operation(summary = "Consulter un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat trouvé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")

    @GetMapping("/{id}")
    public ContratDTO findById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return apiMapper.toDto(contratService.findById(id));
    }

    @Operation(summary = "Créer un contrat (avec ses paiements)")

            @ApiResponse(responseCode = "201", description = "Contrat créé")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO create(@Valid @RequestBody ContratDTO dto) {
        return apiMapper.toDto(contratService.create(apiMapper.toEntity(dto)));
    }

    @Operation(summary = "Modifier un contrat")

            @ApiResponse(responseCode = "200", description = "Contrat modifié")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
            @ApiResponse(responseCode = "400", description = "Données invalides")

    @PutMapping("/{id}")
    public ContratDTO update(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @Valid @RequestBody ContratDTO dto) {
        return apiMapper.toDto(contratService.update(id, apiMapper.toEntity(dto)));
    }

    @Operation(summary = "Supprimer un contrat (et ses paiements)")

            @ApiResponse(responseCode = "204", description = "Contrat supprimé")
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        contratService.deleteById(id);
    }
    @PostMapping("/affecter-reservation")
    public ContratDTO affecterContratAReservation(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateSignature,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateDebut,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateFin) {

        return contratService.affecterContratAReservation(
                dateSignature, dateDebut, dateFin);
    }
}

