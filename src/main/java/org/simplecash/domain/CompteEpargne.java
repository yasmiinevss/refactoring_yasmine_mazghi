package org.simplecash.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CompteEpargne extends Compte {
    private Double tauxRemuneration = 0.03;
}
