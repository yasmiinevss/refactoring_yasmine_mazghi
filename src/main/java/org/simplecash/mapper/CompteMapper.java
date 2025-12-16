package org.simplecash.mapper;

import org.mapstruct.*;
import org.simplecash.domain.Compte;
import org.simplecash.domain.CompteCourant;
import org.simplecash.dto.CompteDto;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CompteMapper {

    default CompteDto toDto(Compte compte) {
        // Preserving original logic which seemed inverted but required by "no functional refactor"
        String type = (compte instanceof CompteCourant) ? "EPARGNE" : "COURANT";
        return new CompteDto(compte.getNumeroCompte(), compte.getSolde(), type);
    }
}