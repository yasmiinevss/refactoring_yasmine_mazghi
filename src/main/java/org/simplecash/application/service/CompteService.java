package org.simplecash.application.service;

import lombok.RequiredArgsConstructor;
import org.simplecash.application.port.in.CompteUseCase;
import org.simplecash.application.port.out.ComptePort;
import org.simplecash.domain.Compte;
import org.simplecash.dto.CompteDto;
import org.simplecash.mapper.CompteMapper;

import java.util.List;

@RequiredArgsConstructor
public class CompteService implements CompteUseCase {

    private final ComptePort comptePort;
    private final CompteMapper mapper;

    @Override
    public void crediter(Long idCompte, Double montant) {
        Compte c = comptePort.findById(idCompte).orElseThrow(() -> new RuntimeException("Compte introuvable..."));
        c.setSolde(c.getSolde() + montant);
        comptePort.save(c);
    }

    @Override
    public void debiter(Long idCompte, Double montant) {
        Compte c = comptePort.findById(idCompte).orElseThrow(() -> new RuntimeException("Compte introuvable.."));
        if (c.getSolde() < montant) throw new RuntimeException("Solde insuffisant !! Veuillez saisir un montant inferieur a votre solde !");
        c.setSolde(c.getSolde() - montant);
        comptePort.save(c);
    }

    @Override
    public void virement(Long emetteurId, Long recepteurId, Double montant) {
        // Debiter calls save, Crediter calls save.
        // If transaction is handled at controller/facade level, this is atomic.
        debiter(emetteurId, montant);
        crediter(recepteurId, montant);
    }

    @Override
    public List<CompteDto> getComptesAuditDecouvert() {
        return List.of();
    }
}
