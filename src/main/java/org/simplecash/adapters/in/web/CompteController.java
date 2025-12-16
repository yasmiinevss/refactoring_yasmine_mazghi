package org.simplecash.adapters.in.web;

import lombok.RequiredArgsConstructor;
import org.simplecash.application.port.in.CompteUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("comptes")
@RequiredArgsConstructor
@Transactional // Vital for virement atomicity
public class CompteController {

    private final CompteUseCase useCase;

    // URL = POST /comptes/1/crediter?montant=100
    @PostMapping("{id}/crediter")
    public ResponseEntity<String> crediter(@PathVariable Long id, @RequestParam Double montant) {
        useCase.crediter(id, montant);
        return ResponseEntity.ok("Crédit effectué");
    }

    // URL = POST /comptes/1/debiter?montant=50
    @PostMapping("{id}/debiter")
    public ResponseEntity<String> debiter(@PathVariable Long id, @RequestParam Double montant) {
        useCase.debiter(id, montant);
        return ResponseEntity.ok("Débit effectué");
    }
    // URL =  POST /comptes/virement?emetteur=1&recepteur=2&montant=50
    @PostMapping("virement")
    public ResponseEntity<String> faireVirement(
            @RequestParam Long emetteur,
            @RequestParam Long recepteur,
            @RequestParam Double montant) {

        useCase.virement(emetteur, recepteur, montant);
        return ResponseEntity.ok("Virement de " + montant + "€ effectue du client " + emetteur + " vers le client " + recepteur + " !");
    }
}
