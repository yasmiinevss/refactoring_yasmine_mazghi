package org.simplecash.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CompteCourant extends Compte {
    private Double decouvertAutorise = 1000.0;
}
