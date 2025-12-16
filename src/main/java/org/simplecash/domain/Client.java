package org.simplecash.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Client {
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    @ToString.Exclude
    private Conseiller conseiller;

    @ToString.Exclude
    private List<Compte> comptes = new ArrayList<>();
}
