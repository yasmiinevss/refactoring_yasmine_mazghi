package org.simplecash.adapters.out.persistence;

import lombok.RequiredArgsConstructor;
import org.simplecash.adapters.out.persistence.mapper.PersistenceMapper;
import org.simplecash.adapters.out.persistence.repository.ClientRepository;
import org.simplecash.application.port.out.ClientPort;
import org.simplecash.domain.Client;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientPort {
    private final ClientRepository repository;
    private final PersistenceMapper mapper;

    @Override
    public List<Client> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Client save(Client client) {
        var entity = mapper.toEntity(client);
        var saved = repository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }
}
