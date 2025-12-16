package org.simplecash.application.service;

import lombok.RequiredArgsConstructor;
import org.simplecash.application.port.in.ClientUseCase;
import org.simplecash.application.port.out.ClientPort;
import org.simplecash.application.port.out.ConseillerPort;
import org.simplecash.domain.Client;
import org.simplecash.domain.Conseiller;
import org.simplecash.dto.ClientCreateDto;
import org.simplecash.dto.ClientDto;
import org.simplecash.dto.ClientUpdateDto;
import org.simplecash.mapper.ClientMapper;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class ClientService implements ClientUseCase {
    private final ClientPort clientPort;
    private final ConseillerPort conseillerPort;
    private final ClientMapper mapper;

    @Override
    public List<ClientDto> findAll() {
        return clientPort.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public ClientDto save(ClientCreateDto dto) {
        Conseiller conseiller = conseillerPort.findById(dto.conseillerId())
                .orElseThrow(() -> new RuntimeException("Conseiller non trouve..."));

        Client domain = mapper.toDomain(dto);
        domain.setConseiller(conseiller);

        Client saved = clientPort.save(domain);
        return mapper.toDto(saved);
    }

    @Override
    public Optional<ClientDto> findById(Long id) {
        return clientPort.findById(id).map(mapper::toDto);
    }

    @Override
    public Optional<ClientDto> update(Long id, ClientUpdateDto dto) {
        return clientPort.findById(id).map(existingClient -> {
            mapper.updateDomain(existingClient, dto);
            if (dto.conseillerId() != null) {
                Conseiller c = conseillerPort.findById(dto.conseillerId())
                        .orElseThrow(() -> new RuntimeException("Conseiller non trouve."));
                existingClient.setConseiller(c);
            }
            // Explicit save required for Domain objects
            Client saved = clientPort.save(existingClient);
            return mapper.toDto(saved);
        });
    }
}
