package org.simplecash.adapters.out.persistence;

import lombok.RequiredArgsConstructor;
import org.simplecash.adapters.out.persistence.mapper.PersistenceMapper;
import org.simplecash.adapters.out.persistence.repository.CompteRepository;
import org.simplecash.application.port.out.ComptePort;
import org.simplecash.domain.Compte;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ComptePersistenceAdapter implements ComptePort {
    private final CompteRepository repository;
    private final PersistenceMapper mapper;

    @Override
    public Optional<Compte> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Compte save(Compte compte) {
        var entity = mapper.toEntity(compte);
        var saved = repository.save(entity);
        return mapper.toDomain(saved);
    }
}
