package org.simplecash.application.port.out;

import org.simplecash.domain.Client;
import java.util.List;
import java.util.Optional;

public interface ClientPort {
    List<Client> findAll();
    Client save(Client client);
    Optional<Client> findById(Long id);
}
