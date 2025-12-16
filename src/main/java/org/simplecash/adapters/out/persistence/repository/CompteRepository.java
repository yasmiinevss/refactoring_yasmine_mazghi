package org.simplecash.adapters.out.persistence.repository;

import org.simplecash.adapters.out.persistence.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
