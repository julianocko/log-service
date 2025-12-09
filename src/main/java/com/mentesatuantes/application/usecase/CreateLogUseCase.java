package com.mentesatuantes.application.usecase;

import com.mentesatuantes.application.command.LogCommand;
import com.mentesatuantes.domain.entity.DomainType;
import com.mentesatuantes.domain.entity.Log;
import com.mentesatuantes.domain.entity.ServiceOwner;
import com.mentesatuantes.domain.exception.LogException;
import com.mentesatuantes.domain.exception.LogNotFoundException;
import com.mentesatuantes.domain.mapper.LogCommandToDomain;
import com.mentesatuantes.domain.message.ErrorMessage;
import com.mentesatuantes.domain.repository.FindDomainType;
import com.mentesatuantes.domain.repository.FindServiceOwner;
import com.mentesatuantes.domain.repository.InsertLog;
import lombok.RequiredArgsConstructor;

/**
 * Use case for creating a log entry.
 *
 * @author Juliano Cezar Carnieletto
 */
@RequiredArgsConstructor
public class CreateLogUseCase {

    private final FindServiceOwner findServiceOwner;

    private final FindDomainType findDomainType;

    private final InsertLog insertLog;

    public void execute(LogCommand logCommand) throws LogException {

        ServiceOwner serviceOwner = getServiceOwner(logCommand);

        DomainType domainType = getDomainType(logCommand);

        Log domain = LogCommandToDomain.toDomain(logCommand, serviceOwner, domainType);
        insertLog.insert(domain);
    }

    private DomainType getDomainType(LogCommand logCommand) {
        DomainType domainType = findDomainType.findByName(logCommand.getDomainType());
        if (domainType == null) {
            throw new LogNotFoundException(CreateLogUseCase.class.getName(),
                    ErrorMessage.FIND_DOMAIN_TYPE_BY_NAME_NOT_FOUND.getCode(),
                    ErrorMessage.FIND_DOMAIN_TYPE_BY_NAME_NOT_FOUND.getMessage(),
                    ErrorMessage.FIND_DOMAIN_TYPE_BY_NAME_NOT_FOUND.getDetailMessage());
        }
        return domainType;
    }

    private ServiceOwner getServiceOwner(LogCommand logCommand) {
        ServiceOwner serviceOwner = findServiceOwner.findById(logCommand.getServiceOwner());
        if (serviceOwner == null) {
            throw new LogNotFoundException(CreateLogUseCase.class.getName(),
                    ErrorMessage.FIND_SERVICE_OWNER_BY_ID_NOT_FOUND.getCode(),
                    ErrorMessage.FIND_SERVICE_OWNER_BY_ID_NOT_FOUND.getMessage(),
                    ErrorMessage.FIND_SERVICE_OWNER_BY_ID_NOT_FOUND.getDetailMessage());
        }
        return serviceOwner;
    }
}
