package org.simplecash.application.port.out;

import org.simplecash.domain.Compte;
import java.util.Optional;

public interface ComptePort {
    Optional<Compte> findById(Long id);
    Compte save(Compte compte);
}
