package org.simplecash.adapters.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.simplecash.application.port.in.ConseillerUseCase;
import org.simplecash.dto.ConseillerCreateDto;
import org.simplecash.dto.ConseillerDto;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("conseillers")
@RequiredArgsConstructor
@Transactional
public class ConseillerController {

    private final ConseillerUseCase useCase;

    @GetMapping
    public List<ConseillerDto> getAll() {
        return useCase.findAll();
    }

    @PostMapping
    public ConseillerDto create(@RequestBody @Valid ConseillerCreateDto dto) {
        return useCase.save(dto);
    }
}