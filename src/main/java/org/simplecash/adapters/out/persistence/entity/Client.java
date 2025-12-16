package org.simplecash.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    // Lien vers le Conseiller => le client a un seul conseiller qui lui a plusieurs clients donc ManyToOne
    @ManyToOne
    // Faire le lien dans la table
    @JoinColumn(name = "conseiller_id")
    private Conseiller conseiller;

    // Le client peut avoir plusieurs comptes
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Compte> comptes = new ArrayList<>();
}
