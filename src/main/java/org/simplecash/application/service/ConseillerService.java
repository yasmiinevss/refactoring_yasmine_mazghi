package org.simplecash.application.service;

import lombok.RequiredArgsConstructor;
import org.simplecash.application.port.in.ConseillerUseCase;
import org.simplecash.application.port.out.ConseillerPort;
import org.simplecash.domain.Conseiller;
import org.simplecash.dto.ConseillerCreateDto;
import org.simplecash.dto.ConseillerDto;
import org.simplecash.mapper.ConseillerMapper;

import java.util.List;

@RequiredArgsConstructor
public class ConseillerService implements ConseillerUseCase {
    private final ConseillerPort repository; // Port named 'repository' in old code, 'port' better but consistent naming is fine.
    private final ConseillerMapper mapper;

    @Override
    public List<ConseillerDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public ConseillerDto save(ConseillerCreateDto dto) {
        Conseiller domain = mapper.toDomain(dto);
        Conseiller saved = repository.save(domain);
        return mapper.toDto(saved);
    }
}
