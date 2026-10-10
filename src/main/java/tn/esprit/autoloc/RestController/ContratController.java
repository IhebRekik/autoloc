package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@Tag(name = "Contrats")
@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @Operation(description = "Ajouter un contrat")
    @PostMapping("/add")
    public Contrat add(@RequestBody Contrat contrat) {
        return contratService.add(contrat);
    }

    @Operation(description = "Modifier un contrat")
    @PutMapping("/update")
    public Contrat update(@RequestBody Contrat contrat) {
        return contratService.update(contrat);
    }

    @Operation(description = "Récupérer un contrat par son identifiant")
    @GetMapping("/find/{id}")
    public Contrat retrieveById(@PathVariable Long id) {
        return contratService.retrieveById(id);
    }

    @Operation(description = "Lister tous les contrats")
    @GetMapping
    public List<Contrat> retrieveAll() {
        return contratService.retrieveAll();
    }

    @Operation(description = "Supprimer un contrat")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        contratService.delete(id);
    }
}
