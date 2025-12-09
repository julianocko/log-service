package com.mentesatuantes.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception thrown when there is an error persisting a log entry.
 *
 * @author Juliano Cezar Carnieletto
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class LogNotFoundException extends LogException {
    public LogNotFoundException(String source, String code, String message, String detailMessage) {
        super(source, code, message, detailMessage, HttpStatus.NOT_FOUND);
    }
}
