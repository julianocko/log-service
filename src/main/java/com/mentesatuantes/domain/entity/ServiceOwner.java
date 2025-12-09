package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.vo.ServiceOwnerNameVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Entity representing a Service Owner.
 *
 * @author Juliano Cezar Carnieletto
 */
@Getter
@Builder
@AllArgsConstructor
public class ServiceOwner {

    private UUID id;
    private boolean active;
    private ServiceOwnerNameVO name;
    private LocalDateTime createdAt;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ServiceOwner that = (ServiceOwner) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
