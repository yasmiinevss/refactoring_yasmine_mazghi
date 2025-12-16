package org.simplecash.adapters.out.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.SubclassMapping;
import org.mapstruct.SubclassMappings;
import org.simplecash.domain.CompteCourant;
import org.simplecash.domain.CompteEpargne;

@Mapper(componentModel = "spring")
public interface PersistenceMapper {

    org.simplecash.domain.Client toDomain(org.simplecash.adapters.out.persistence.entity.Client entity);
    org.simplecash.adapters.out.persistence.entity.Client toEntity(org.simplecash.domain.Client domain);

    org.simplecash.domain.Conseiller toDomain(org.simplecash.adapters.out.persistence.entity.Conseiller entity);
    org.simplecash.adapters.out.persistence.entity.Conseiller toEntity(org.simplecash.domain.Conseiller domain);

    default org.simplecash.domain.Compte toDomain(org.simplecash.adapters.out.persistence.entity.Compte entity) {
        if (entity instanceof org.simplecash.adapters.out.persistence.entity.CompteCourant) {
            return toDomain((org.simplecash.adapters.out.persistence.entity.CompteCourant) entity);
        } else if (entity instanceof org.simplecash.adapters.out.persistence.entity.CompteEpargne) {
            return toDomain((org.simplecash.adapters.out.persistence.entity.CompteEpargne) entity);
        }
        return null; // Or throw exception
    }
    
    default org.simplecash.adapters.out.persistence.entity.Compte toEntity(org.simplecash.domain.Compte domain) {
        if (domain instanceof CompteCourant) {
            return toEntity((CompteCourant) domain);
        } else if (domain instanceof CompteEpargne) {
            return toEntity((CompteEpargne) domain);
        }
        return null;
    }

    org.simplecash.domain.CompteCourant toDomain(org.simplecash.adapters.out.persistence.entity.CompteCourant entity);
    org.simplecash.adapters.out.persistence.entity.CompteCourant toEntity(org.simplecash.domain.CompteCourant domain);

    org.simplecash.domain.CompteEpargne toDomain(org.simplecash.adapters.out.persistence.entity.CompteEpargne entity);
    org.simplecash.adapters.out.persistence.entity.CompteEpargne toEntity(org.simplecash.domain.CompteEpargne domain);
}
