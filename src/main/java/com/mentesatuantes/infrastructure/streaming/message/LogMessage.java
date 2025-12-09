package com.mentesatuantes.infrastructure.streaming.message;

import com.mentesatuantes.domain.enums.LogAction;
import lombok.Data;

import java.util.UUID;

/**
 * Model class representing a log message in the system.
 *
 * @author Juliano Cezar Carnieletto
 */
@Data
public class LogMessage {
    private LogAction action;
    private UUID transactionId;
    private UUID domainId;
    private UUID userId;
    private UUID serviceOwnerId;
    private String domainType;
    private String description;
    private String exception;
    private String errorCode;
    private String errorMessage;
    private String errorDetails;
}
