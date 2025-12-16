package org.simplecash.adapters.out.persistence.repository;

import org.simplecash.adapters.out.persistence.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository  extends JpaRepository<Client, Long> {
}
