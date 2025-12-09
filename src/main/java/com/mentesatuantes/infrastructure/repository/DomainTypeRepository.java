package com.mentesatuantes.infrastructure.repository;

import com.mentesatuantes.domain.entity.DomainType;
import com.mentesatuantes.domain.entity.Log;
import com.mentesatuantes.domain.entity.ServiceOwner;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

/**
 * Repository interface for managing DomainType entities.
 *
 * @author Juliano Cezar Carnieletto
 */
public interface DomainTypeRepository extends Repository<DomainType, UUID> {

    @Query("select * from logs.domain_type where name = :name")
    DomainType findByName(@Param("name") String name);
}