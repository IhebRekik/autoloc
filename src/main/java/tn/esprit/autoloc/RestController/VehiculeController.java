package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;

@Tag(name = "Véhicules")
@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(description = "Ajouter un véhicule")
    @PostMapping("/add")
    public Vehicule add(@RequestBody Vehicule vehicule) {
        return vehiculeService.add(vehicule);
    }

    @Operation(description = "Modifier un véhicule")
    @PutMapping("/update")
    public Vehicule update(@RequestBody Vehicule vehicule) {
        return vehiculeService.update(vehicule);
    }

    @Operation(description = "Récupérer un véhicule par son identifiant")
    @GetMapping("/find/{id}")
    public Vehicule retrieveById(@PathVariable Long id) {
        return vehiculeService.retrieveById(id);
    }

    @Operation(description = "Lister tous les véhicules")
    @GetMapping
    public List<Vehicule> retrieveAll() {
        return vehiculeService.retrieveAll();
    }

    @Operation(description = "Supprimer un véhicule")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.delete(id);
    }

    @Operation(description = "Affecter un véhicule à une agence")
    @PutMapping("/affecter-agence/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @Operation(description = "Affecter un équipement à un véhicule")
    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(description = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
}
