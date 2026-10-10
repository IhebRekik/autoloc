package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Equipement;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@Tag(name = "Équipements")
@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @Operation(description = "Ajouter un équipement")
    @PostMapping("/add")
    public Equipement add(@RequestBody Equipement equipement) {
        return equipementService.add(equipement);
    }

    @Operation(description = "Modifier un équipement")
    @PutMapping("/update")
    public Equipement update(@RequestBody Equipement equipement) {
        return equipementService.update(equipement);
    }

    @Operation(description = "Récupérer un équipement par son identifiant")
    @GetMapping("/find/{id}")
    public Equipement retrieveById(@PathVariable Long id) {
        return equipementService.retrieveById(id);
    }

    @Operation(description = "Lister tous les équipements")
    @GetMapping
    public List<Equipement> retrieveAll() {
        return equipementService.retrieveAll();
    }

    @Operation(description = "Supprimer un équipement")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        equipementService.delete(id);
    }
}
