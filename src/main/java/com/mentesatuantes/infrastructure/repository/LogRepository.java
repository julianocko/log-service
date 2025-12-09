package com.mentesatuantes.infrastructure.repository;

import com.mentesatuantes.domain.entity.Log;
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
public interface LogRepository extends Repository<Log, UUID> {

    @Query("INSERT INTO logs.logs (action, transaction_id, service_id, domain_type, domain_id, user_id, " +
            "description, error_code, error_message, error_details) " +
            "VALUES (cast(:action as logs.\"log_actions\"), :transactionId, :serviceId, :domainType, " +
            ":domainId, :userId, :description, :errorCode, :errorMessage, :errorDetails) RETURNING *")
    Log save(@Param("action") LogAction action,
             @Param("transactionId") UUID transactionId,
             @Param("serviceId") UUID serviceId,
             @Param("domainType") UUID domainType,
             @Param("domainId") UUID domainId,
             @Param("userId") UUID userId,
             @Param("description") String description,
             @Param("errorCode") String errorCode,
             @Param("errorMessage") String errorMessage,
             @Param("errorDetails") String errorDetails);
}