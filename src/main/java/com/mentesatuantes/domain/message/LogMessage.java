package com.mentesatuantes.domain.message;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enum representing log messages for transaction operations.
 * @author juliano Cezar Carnieletto
 */
@AllArgsConstructor
@Getter
public enum LogMessage {

    TRANSACTION_ERROR_MESSAGE("Transaction: {} - Code: {} - Message: {} - Detail: {}"),
    ERROR_MESSAGE("Source: {} - Code: {} - Message: {} - Detail: {}"),
    LOG_START_CONTROLLER("START - controller - {} - Transaction ID: {}"),
    LOG_END_CONTROLLER("END - controller - {} - Transaction ID: {}"),
    LOG_START_USE_CASE(" start - use case - {}"),
    LOG_END_USE_CASE(" end - use case - {}"),
    LOG_START_SERVICE("   start - service - {}"),
    LOG_END_SERVICE("   end - service - {}"),
    LOG_START_REPOSITORY("   start - repository - {}"),
    LOG_END_REPOSITORY("   end - repository - {}"),;

    private final String message;

}