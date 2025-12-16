package org.simplecash.mapper;

import org.mapstruct.*;
import org.simplecash.domain.Conseiller;
import org.simplecash.dto.ConseillerCreateDto;
import org.simplecash.dto.ConseillerDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ConseillerMapper {
    ConseillerDto toDto(Conseiller entity);

    Conseiller toDomain(ConseillerCreateDto dto);
}