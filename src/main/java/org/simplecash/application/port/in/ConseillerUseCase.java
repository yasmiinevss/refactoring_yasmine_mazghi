package org.simplecash.application.port.in;

import org.simplecash.dto.ConseillerCreateDto;
import org.simplecash.dto.ConseillerDto;
import java.util.List;

public interface ConseillerUseCase {
    List<ConseillerDto> findAll();
    ConseillerDto save(ConseillerCreateDto dto);
}
