package org.simplecash.adapters.out.persistence.repository;

import org.simplecash.adapters.out.persistence.entity.Conseiller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConseillerRepository extends JpaRepository<Conseiller, Long> {
}
