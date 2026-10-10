package tn.esprit.autoloc.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entitys.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@Tag(name = "Réservations")
@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(description = "Ajouter une réservation")
    @PostMapping("/add")
    public Reservation add(@RequestBody Reservation reservation) {
        return reservationService.add(reservation);
    }

    @Operation(description = "Modifier une réservation")
    @PutMapping("/update")
    public Reservation update(@RequestBody Reservation reservation) {
        return reservationService.update(reservation);
    }

    @Operation(description = "Récupérer une réservation par son identifiant")
    @GetMapping("/find/{id}")
    public Reservation retrieveById(@PathVariable Long id) {
        return reservationService.retrieveById(id);
    }

    @Operation(description = "Lister toutes les réservations")
    @GetMapping
    public List<Reservation> retrieveAll() {
        return reservationService.retrieveAll();
    }

    @Operation(description = "Supprimer une réservation")
    @DeleteMapping("/remove/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.delete(id);
    }
}
