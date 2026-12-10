package tn.esprit.autoloc.autolocapi.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
import tn.esprit.autoloc.autolocapi.mapper.VehiculeMapper;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDto;
import org.springframework.web.bind.annotation.RequestParam;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import java.time.LocalDate;

@Tag(name = "Véhicules", description = "Gestion des véhicules de la flotte")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper apiMapper;
    private final IVehiculeRepository vehiculeRepository;

    @GetMapping("/recherche/disponibles")
    public List<VehiculeDto> rechercherDisponibles(
            @RequestParam String ville, @RequestParam CategorieVehicule categorie,
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate fin) {
        return vehiculeRepository.findDisponibles(ville, categorie, debut, fin)
                .stream().map(apiMapper::toDto).toList();
    }

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping
    public List<VehiculeDto> findAll() {
        return vehiculeService.findAll().stream().map(apiMapper::toDto).toList();
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/{id}")
    public VehiculeDto findById(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        return apiMapper.toDto(vehiculeService.findById(id));
    }

    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto create(@jakarta.validation.Valid @RequestBody VehiculeDto dto) {
        return apiMapper.toDto(vehiculeService.create(apiMapper.toEntity(dto)));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PutMapping("/{id}")
    public VehiculeDto update(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
            @jakarta.validation.Valid @RequestBody VehiculeDto dto) {
        return apiMapper.toDto(vehiculeService.update(id, apiMapper.toEntity(dto)));
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }
    @PostMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public VehiculeDto affecterVehiculeAEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterVehiculeAEquipement(
                idVehicule, idEquipement);
    }
    @PostMapping("/affecter-maintenance")
    public VehiculeDto affecterMaintenanceAvehicule(
            @RequestParam String description,
            @RequestParam String immatriculation) {

        return vehiculeService.affecterMaintenanceAvehicule(
                description, immatriculation);
    }
}
