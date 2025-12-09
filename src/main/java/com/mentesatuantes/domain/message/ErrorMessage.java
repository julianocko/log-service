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
            "The provided domain type name is null."),
    NULL_ACTION("VO-004", "Log action cannot be null", "The provided log action is null."),
    NULL_TRANSACTION("VO-005", "Transaction ID cannot be null",
            "The provided transaction ID is null."),
    NULL_USER_ID("VO-006", "User ID cannot be null", "The provided user ID is null."),
    NULL_SERVICE_OWNER("VO-007", "Service Owner cannot be null",
            "The provided Service Owner is null."),
    NULL_DOMAIN_TYPE("VO-008", "Domain Type cannot be null",
            "The provided Domain Type is null."),
    LOG_PERSISTENCE_ERROR("VO-009", "Error persisting log",
            "An error occurred while trying to persist the log entry."),
    FIND_SERVICE_OWNER_BY_ID("VO-010", "Error finding Service Owner by ID",
            "An error occurred while trying to find the Service Owner by the provided ID."),
    FIND_SERVICE_OWNER_BY_ID_NOT_FOUND("VO-011", "Service Owner not found by ID",
            "No Service Owner exists with the provided ID."),
    FIND_DOMAIN_TYPE_BY_NAME_NOT_FOUND("VO-012", "Domain Type not found by name",
            "No Domain Type exists with the provided name."),
    FIND_DOMAIN_TYPE_BY_NAME("VO-013", "Error finding Domain Type by name",
            "An error occurred while trying to find the Domain Type by the provided name.");

    private final String code;
    private final String message;
    private final String detailMessage;

}
