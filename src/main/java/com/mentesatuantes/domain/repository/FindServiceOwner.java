package com.mentesatuantes.domain.repository;

import com.mentesatuantes.domain.entity.ServiceOwner;
import com.mentesatuantes.domain.exception.LogException;

import java.util.UUID;

/**
 * Repository interface for finding ServiceOwner entities.
 *
 * @author Juliano Cezar Carnieletto
 */
public interface FindServiceOwner {

    ServiceOwner findById(UUID id) throws LogException;
}
