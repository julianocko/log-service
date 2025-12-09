package com.mentesatuantes.application.command;


import com.mentesatuantes.domain.enums.LogAction;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Command class representing a log entry to be created.
 *
 * @author Juliano Cezar Carnieletto
 */
@Builder
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class LogCommand {

    private UUID id;
    private LogAction action;
    private UUID transactionId;
    private UUID domainId;
    private UUID userId;
    private UUID serviceOwner;
    private String domainType;
    private String description;
    private String exception;
    private String errorCode;
    private String errorMessage;
    private String errorDetails;
    private LocalDateTime createdAt;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LogCommand log = (LogCommand) o;
        return Objects.equals(id, log.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
