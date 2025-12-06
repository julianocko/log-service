package com.mentesatuantes.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Custom exception class for handling illegal argument exceptions with logging.
 * @author Juliano Cezar Carnieletto
 */
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class LogIllegalArgumentException extends LogException {
    public LogIllegalArgumentException(String source, String code, String message, String detailMessage) {
        super(source, code, message, detailMessage, HttpStatus.BAD_REQUEST);
    }
}
