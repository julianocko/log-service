package com.mentesatuantes.domain.entity;

import lombok.*;

/**
 * Error-specific Log entity extending base Log.
 * Provides convenience constructors for different use cases.
 * @author Juliano Cezar Carnieletto
 */
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class LogError extends Log {
    private String exception;
    private String errorCode;
    private String errorMessage;
    private String errorDetails;
}