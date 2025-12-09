package com.mentesatuantes.infrastructure.impl;

import com.mentesatuantes.domain.entity.Log;
import com.mentesatuantes.domain.exception.LogException;
import com.mentesatuantes.domain.exception.LogPersistenceException;
import com.mentesatuantes.domain.message.ErrorMessage;
import com.mentesatuantes.domain.repository.InsertLog;
import com.mentesatuantes.infrastructure.repository.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class InsertLogImpl implements InsertLog {

    private final LogRepository logRepository;

    @Override
    public void insert(Log log) throws LogException {

        try {
            logRepository.save(log.getAction(),
                    log.getTransactionId(),
                    log.getServiceOwner().getId(),
                    log.getDomainType().getId(),
                    log.getDomainId(),
                    log.getUserId(),
                    log.getDescription(),
                    null,
                    null,
                    null
            );
        } catch (Exception e) {
            throw new LogPersistenceException(InsertLogImpl.class.getName(), ErrorMessage.LOG_PERSISTENCE_ERROR.getCode(),
                    ErrorMessage.LOG_PERSISTENCE_ERROR.getMessage(), e.getMessage());
        }
    }
}
