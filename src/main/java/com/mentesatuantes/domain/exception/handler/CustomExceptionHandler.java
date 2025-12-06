package com.mentesatuantes.domain.exception.handler;


import com.mentesatuantes.domain.exception.LogException;
import com.mentesatuantes.domain.exception.model.ExceptionMessage;
import com.mentesatuantes.domain.exception.model.ExceptionResponse;
import com.mentesatuantes.domain.message.LogMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Custom exception handler to manage application exceptions and provide meaningful responses.
 *
 * @author Juliano Cezar Carnieletto
 */
@Slf4j
@RestController
@ControllerAdvice
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        List<ExceptionMessage> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .map(msg -> new ExceptionMessage("VAL-001", msg, null))
                .collect(Collectors.toList());
        ExceptionResponse exceptionResponse = ExceptionResponse.builder()
                .timestamp(LocalDateTime.now())
                .errors(errors)
                .build();
        return new ResponseEntity<>(exceptionResponse, status);
    }

    @ExceptionHandler(Exception.class)
    public final ResponseEntity<?> handleAllException(Exception ex, WebRequest request) {
        ExceptionResponse exceptionResponse = ExceptionResponse.builder()
                .timestamp(LocalDateTime.now())
                .errors(List.of(new ExceptionMessage("GEN-001", ex.getMessage(), null)))
                .build();
        return new ResponseEntity<>(exceptionResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(LogException.class)
    public final ResponseEntity<?> logException(LogException ex, WebRequest request) {
        log.error(LogMessage.ERROR_MESSAGE.getMessage(), ex.getSource(), ex.getCode(), ex.getDetailMessage(),
                ex.getDetailMessage());
        ExceptionResponse exceptionResponse = ExceptionResponse.builder()
                .timestamp(LocalDateTime.now())
                .errors(List.of(new ExceptionMessage(ex.getCode(), ex.getMessage(), ex.getDetailMessage())))
                .build();
        return new ResponseEntity<>(exceptionResponse, ex.getStatus());
    }

}