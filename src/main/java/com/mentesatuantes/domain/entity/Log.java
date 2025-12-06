package com.mentesatuantes.domain.entity;


import com.mentesatuantes.domain.enums.LogAction;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Builder
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Log {

    private UUID id;
    private LogAction action;
    private UUID transactionId;
    private UUID domainId;
    private UUID userId;
    private ServiceOwner serviceOwner;
    private DomainType domainType;
    private String description;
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
