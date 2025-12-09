package com.mentesatuantes.infrastructure.impl;

import com.mentesatuantes.domain.entity.DomainType;
import com.mentesatuantes.domain.exception.LogException;
import com.mentesatuantes.domain.exception.LogPersistenceException;
import com.mentesatuantes.domain.message.ErrorMessage;
import com.mentesatuantes.domain.repository.FindDomainType;
import com.mentesatuantes.infrastructure.repository.DomainTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Implementation of the FindDomainType repository interface.
 *
 * @author Juliano Cezar Carnieletto
 */
@Repository
@RequiredArgsConstructor
public class FindDomainTypeImpl implements FindDomainType {

    private final DomainTypeRepository domainTypeRepository;

    @Override
    public DomainType findByName(String name) throws LogException {
        try {
            return domainTypeRepository.findByName(name);
        } catch (Exception e) {
            throw new LogPersistenceException(FindDomainTypeImpl.class.getName(),
                    ErrorMessage.FIND_DOMAIN_TYPE_BY_NAME.getCode(), ErrorMessage.FIND_DOMAIN_TYPE_BY_NAME.getMessage(),
                    e.getMessage());
        }
    }
}
