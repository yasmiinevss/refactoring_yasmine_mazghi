package org.simplecash.domain;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public abstract class Compte {
    private Long id;
    private String numeroCompte;
    private Double solde = 0.0;
    private LocalDate dateOuverture = LocalDate.now();
    private Client client;
}
