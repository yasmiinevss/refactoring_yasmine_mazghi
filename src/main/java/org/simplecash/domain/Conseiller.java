package org.simplecash.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Conseiller {
    private Long id;
    private String nom;
    private String prenom;

    @ToString.Exclude
    private List<Client> clients = new ArrayList<>();
}
