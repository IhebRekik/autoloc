package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

@Tag(name = "Paiements")
@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;

    @Operation(description = "Ajouter un paiement")
    @PostMapping("/add")
    public Paiement add(@RequestBody Paiement paiement) {
        return paiementService.add(paiement);
    }

    @Operation(description = "Modifier un paiement")
    @PutMapping("/update")
    public Paiement update(@RequestBody Paiement paiement) {
        return paiementService.update(paiement);
    }

    @Operation(description = "Récupérer un paiement par son identifiant")
    @GetMapping("/find/{id}")
    public Paiement retrieveById(@PathVariable Long id) {
        return paiementService.retrieveById(id);
    }

    @Operation(description = "Lister tous les paiements")
    @GetMapping
    public List<Paiement> retrieveAll() {
        return paiementService.retrieveAll();
    }

    @Operation(description = "Supprimer un paiement")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        paiementService.delete(id);
    }
}
