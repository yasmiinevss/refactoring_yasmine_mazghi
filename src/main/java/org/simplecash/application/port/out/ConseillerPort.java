package org.simplecash.application.port.out;

import org.simplecash.domain.Conseiller;
import java.util.List;
import java.util.Optional;

public interface ConseillerPort {
    List<Conseiller> findAll();
    Optional<Conseiller> findById(Long id);
    Conseiller save(Conseiller conseiller);
}
