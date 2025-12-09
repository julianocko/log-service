package com.mentesatuantes.infrastructure.streaming.mapper;

import com.mentesatuantes.application.command.LogCommand;
import com.mentesatuantes.infrastructure.streaming.message.LogMessage;

/**
 * Mapper class to convert LogMessage to LogCommand.
 *
 * @author Juliano Cezar Carnieletto
 */
public class LogMessageToCommand {

    public LogCommand toCommand(LogMessage message) {

        return LogCommand.builder()
                .action(message.getAction())
                .transactionId(message.getTransactionId())
                .domainId(message.getDomainId())
                .userId(message.getUserId())
                .serviceOwner(message.getServiceOwnerId())
                .domainType(message.getDomainType())
                .description(message.getDescription())
                .exception(message.getException())
                .errorCode(message.getErrorCode())
                .errorMessage(message.getErrorMessage())
                .errorDetails(message.getErrorDetails())
                .build();
    }
}
