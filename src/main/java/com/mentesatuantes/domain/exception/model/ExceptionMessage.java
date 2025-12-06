package com.mentesatuantes.domain.exception.model;

/**
 * Record representing an exception message with code, message, and details.
 *
 * @param code           the error code
 * @param message        the error message
 * @param messageDetails additional details about the error
 *
 * @author Juliano Cezar Carnieletto
 */
public record ExceptionMessage(
        String code, String message, String messageDetails
) {
}
