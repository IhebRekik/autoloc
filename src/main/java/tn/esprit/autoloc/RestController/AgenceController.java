package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@Tag(name = "Agences")
@RestController
@RequestMapping("/api/agence")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(description = "Ajouter une agence")
    @PostMapping("/add")
    public Agence add(@RequestBody Agence agence) {
        return agenceService.add(agence);
    }

    @Operation(description = "Modifier une agence")
    @PutMapping("/update")
    public Agence update(@RequestBody Agence agence) {
        return agenceService.update(agence);
    }

    @Operation(description = "Récupérer une agence par son identifiant")
    @GetMapping("/find/{id}")
    public Agence retrieveById(@PathVariable Long id) {
        return agenceService.retrieveById(id);
    }

    @Operation(description = "Lister toutes les agences")
    @GetMapping
    public List<Agence> retrieveAll() {
        return agenceService.retrieveAll();
    }

    @Operation(description = "Supprimer une agence")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        agenceService.delete(id);
    }
}
