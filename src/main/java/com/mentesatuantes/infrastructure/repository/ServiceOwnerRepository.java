package com.mentesatuantes.infrastructure.repository;

import com.mentesatuantes.domain.entity.Log;
import com.mentesatuantes.domain.entity.ServiceOwner;
import com.mentesatuantes.domain.enums.LogAction;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

/**
 * Repository interface for managing Log entities.
 *
 * @author Juliano Cezar Carnieletto
 */
public interface ServiceOwnerRepository extends Repository<ServiceOwner, UUID> {

    @Query("select * from logs.service_owner where id = :id")
    ServiceOwner findById(@Param("id") UUID id);
}