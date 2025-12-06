package com.mentesatuantes.domain.message;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Enum representing error messages for various domain value objects (VOs).
 * @author juliano Cezar Carnieletto
 */
@Getter
@AllArgsConstructor
public enum ErrorMessage {

    // VO Errors
    VO_UPPER_NAME_NULL("VO-001", "Name cannot be null",
            "The provided name for uppercase conversion is null."),
    SERVICE_OWNER_VO_NAME_NULL("VO-002", "Service Owner name cannot be null",
            "The provided name for Service Owner is null."),
    DOMAIN_TYPE_VO_NAME_NULL("VO-003", "Domain Type name cannot be null",
            "The provided domain type name is null."),;

    private final String code;
    private final String message;
    private final String detailMessage;

}
