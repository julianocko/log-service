package com.mentesatuantes.domain.mapper;

import com.mentesatuantes.application.command.LogCommand;
import com.mentesatuantes.domain.entity.DomainType;
import com.mentesatuantes.domain.entity.Log;
import com.mentesatuantes.domain.entity.ServiceOwner;
import com.mentesatuantes.domain.enums.LogAction;
import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import com.mentesatuantes.domain.message.ErrorMessage;

import java.util.UUID;

/**
 * Builder class to convert LogCommand to Log domain entity.
 *
 * @author Juliano Cezar Carnieletto
 */
public class LogCommandToDomain {

    private static final String CLASS_NAME = LogCommandToDomain.class.getName();

    public static Log toDomain(LogCommand command, ServiceOwner serviceOwner, DomainType domainType) throws LogIllegalArgumentException {
        return Log.builder()
                .action(getAction(command))
                .transactionId(getTransactionId(command))
                .domainId(command.getDomainId())
                .userId(getUserId(command))
                .serviceOwner(serviceOwner)
                .domainType(domainType)
                .description(command.getDescription())
                .build();
    }



    private static LogAction getAction(LogCommand command) {
        if (command.getAction() == null) {
            throw new LogIllegalArgumentException(CLASS_NAME, ErrorMessage.NULL_ACTION.getCode(),
                    ErrorMessage.NULL_ACTION.getMessage(), ErrorMessage.NULL_ACTION.getDetailMessage());
        }
        return command.getAction();
    }

    private static UUID getTransactionId(LogCommand command) {

        if (command.getTransactionId() == null) {
            throw new LogIllegalArgumentException(CLASS_NAME, ErrorMessage.NULL_TRANSACTION.getCode(),
                    ErrorMessage.NULL_TRANSACTION.getMessage(), ErrorMessage.NULL_TRANSACTION.getDetailMessage());
        }
        return command.getTransactionId();
    }

    private static UUID getUserId(LogCommand command) {

        if (command.getUserId() == null) {
            throw new LogIllegalArgumentException(CLASS_NAME, ErrorMessage.NULL_USER_ID.getCode(),
                    ErrorMessage.NULL_USER_ID.getMessage(), ErrorMessage.NULL_USER_ID.getDetailMessage());
        }
        return command.getUserId();
    }
}
