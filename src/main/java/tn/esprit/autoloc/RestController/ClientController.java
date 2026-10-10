package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Client;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@Tag(name = "Clients")
@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @Operation(description = "Ajouter un client")
    @PostMapping("/add")
    public Client add(@RequestBody Client client) {
        return clientService.add(client);
    }

    @Operation(description = "Modifier un client")
    @PutMapping("/update")
    public Client update(@RequestBody Client client) {
        return clientService.update(client);
    }

    @Operation(description = "Récupérer un client par son identifiant")
    @GetMapping("/find/{id}")
    public Client retrieveById(@PathVariable Long id) {
        return clientService.retrieveById(id);
    }

    @Operation(description = "Lister tous les clients")
    @GetMapping
    public List<Client> retrieveAll() {
        return clientService.retrieveAll();
    }

    @Operation(description = "Supprimer un client")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        clientService.delete(id);
    }
}
