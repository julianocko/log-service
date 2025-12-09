package com.mentesatuantes.domain.repository;

import com.mentesatuantes.domain.entity.DomainType;
import com.mentesatuantes.domain.exception.LogException;

/**
 * Repository interface for finding DomainType entities.
 *
 * @author Juliano Cezar Carnieletto
 */
public interface FindDomainType {

    DomainType findByName(String name) throws LogException;
}
