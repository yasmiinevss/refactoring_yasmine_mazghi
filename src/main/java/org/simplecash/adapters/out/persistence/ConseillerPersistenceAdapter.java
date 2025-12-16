package org.simplecash.adapters.out.persistence;

import lombok.RequiredArgsConstructor;
import org.simplecash.adapters.out.persistence.mapper.PersistenceMapper;
import org.simplecash.adapters.out.persistence.repository.ConseillerRepository;
import org.simplecash.application.port.out.ConseillerPort;
import org.simplecash.domain.Conseiller;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ConseillerPersistenceAdapter implements ConseillerPort {
    private final ConseillerRepository repository;
    private final PersistenceMapper mapper;

    @Override
    public List<Conseiller> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Conseiller> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Conseiller save(Conseiller conseiller) {
        var entity = mapper.toEntity(conseiller);
        var saved = repository.save(entity);
        return mapper.toDomain(saved);
    }
}
