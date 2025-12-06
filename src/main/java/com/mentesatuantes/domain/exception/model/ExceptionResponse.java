package com.mentesatuantes.domain.exception.model;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Record representing a structured exception response.
 *
 * @param timestamp The time when the exception occurred.
 * @param errors    A list of exception messages detailing the errors.
 * @author Juliano Cezar Carnieletto
 */
@Builder
public record ExceptionResponse(
        LocalDateTime timestamp,
        List<ExceptionMessage> errors
        ) {
}
