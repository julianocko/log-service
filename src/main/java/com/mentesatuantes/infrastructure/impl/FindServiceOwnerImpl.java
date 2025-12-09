package com.mentesatuantes.infrastructure.impl;

import com.mentesatuantes.domain.entity.ServiceOwner;
import com.mentesatuantes.domain.exception.LogException;
import com.mentesatuantes.domain.exception.LogPersistenceException;
import com.mentesatuantes.domain.message.ErrorMessage;
import com.mentesatuantes.domain.repository.FindServiceOwner;
import com.mentesatuantes.infrastructure.repository.ServiceOwnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Implementation of the FindServiceOwner repository interface.
 *
 * @author Juliano Cezar Carnieletto
 */
@Repository
@RequiredArgsConstructor
public class FindServiceOwnerImpl implements FindServiceOwner {
    private final ServiceOwnerRepository serviceOwnerRepository;
    @Override
    public ServiceOwner findById(UUID id) throws LogException {
        try {
            return serviceOwnerRepository.findById(id);
        } catch (Exception e) {
            throw new LogPersistenceException(ServiceOwnerRepository.class.getName(),
                    ErrorMessage.FIND_SERVICE_OWNER_BY_ID.getCode(), ErrorMessage.FIND_SERVICE_OWNER_BY_ID.getMessage(),
                    e.getMessage());
        }
    }
}
