package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Employe;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@Tag(name = "Employés")
@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;

    @Operation(description = "Ajouter un employé")
    @PostMapping("/add")
    public Employe add(@RequestBody Employe employe) {
        return employeService.add(employe);
    }

    @Operation(description = "Modifier un employé")
    @PutMapping("/update")
    public Employe update(@RequestBody Employe employe) {
        return employeService.update(employe);
    }

    @Operation(description = "Récupérer un employé par son identifiant")
    @GetMapping("/find/{id}")
    public Employe retrieveById(@PathVariable Long id) {
        return employeService.retrieveById(id);
    }

    @Operation(description = "Lister tous les employés")
    @GetMapping
    public List<Employe> retrieveAll() {
        return employeService.retrieveAll();
    }

    @Operation(description = "Supprimer un employé")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        employeService.delete(id);
    }

    @Operation(description = "Affecter un employé à une agence")
    @PutMapping("/affecter/{idEmploye}/{idAgence}")
    public Employe affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }

    @Operation(description = "Désaffecter un employé de son agence")
    @PutMapping("/desaffecter/{idEmploye}")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }
}
