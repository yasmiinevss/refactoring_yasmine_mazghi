package org.simplecash.adapters.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.simplecash.application.port.in.ClientUseCase;
import org.simplecash.dto.ClientCreateDto;
import org.simplecash.dto.ClientDto;
import org.simplecash.dto.ClientUpdateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
@Transactional // Ensure transaction spanning for use cases if needed
public class ClientController {
    private final ClientUseCase useCase;

    @GetMapping
    List<ClientDto> getClients() {
        return useCase.findAll();
    }

    @PostMapping
    ClientDto save(@RequestBody @Valid ClientCreateDto dto) {
        return useCase.save(dto);
    }

    @GetMapping("{id}")
    ResponseEntity<ClientDto> getClient(@PathVariable long id) {
        return useCase.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("{id}")
    ResponseEntity<ClientDto> updateClient(@PathVariable long id, @RequestBody @Valid ClientUpdateDto dto) {
        return useCase.update(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}