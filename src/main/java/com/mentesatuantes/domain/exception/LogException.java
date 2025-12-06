package com.mentesatuantes.domain.exception;


import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Custom exception class for logging exceptions with additional details.
 * @author Juliano Cezar Carnieletto
 */
@Getter
public class LogException extends RuntimeException {

    private final String source;
    private final String code;
    private final String message;
    private final String detailMessage;
    private final HttpStatus status;

    public LogException(String source, String code, String message, String detailMessage, HttpStatus status) {
        super(message);
        this.source = source;
        this.code = code;
        this.message = message;
        this.detailMessage = detailMessage;
        this.status = status;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
