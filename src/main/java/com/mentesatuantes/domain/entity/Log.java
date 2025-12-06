package com.mentesatuantes.domain.entity;


import com.mentesatuantes.domain.enums.LogTypes;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Builder
@Getter @Setter
@AllArgsConstructor
public class Log {

    private UUID id;
    private UUID transactionId;
    private UUID domainId;
    private UUID userId;
    private ServiceOwner serviceOwner;
    private DomainType domainType;
    private LogTypes type;
    private String oldDomain;
    private String newDomain;
    private String description;
    private String exception;
    private String errorCode;
    private String errorMessage;
    private String errorDetails;
    private LocalDateTime createdAt;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Log log = (Log) o;
        return Objects.equals(id, log.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
