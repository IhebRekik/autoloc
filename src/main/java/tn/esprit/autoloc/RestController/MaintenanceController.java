package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.util.List;

@Tag(name = "Maintenances")
@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @Operation(description = "Ajouter une maintenance")
    @PostMapping("/add")
    public Maintenance add(@RequestBody Maintenance maintenance) {
        return maintenanceService.add(maintenance);
    }

    @Operation(description = "Modifier une maintenance")
    @PutMapping("/update")
    public Maintenance update(@RequestBody Maintenance maintenance) {
        return maintenanceService.update(maintenance);
    }

    @Operation(description = "Récupérer une maintenance par son identifiant")
    @GetMapping("/find/{id}")
    public Maintenance retrieveById(@PathVariable Long id) {
        return maintenanceService.retrieveById(id);
    }

    @Operation(description = "Lister toutes les maintenances")
    @GetMapping
    public List<Maintenance> retrieveAll() {
        return maintenanceService.retrieveAll();
    }

    @Operation(description = "Supprimer une maintenance")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        maintenanceService.delete(id);
    }
}
