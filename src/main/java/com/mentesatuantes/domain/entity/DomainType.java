package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.vo.DomainTypeNameVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.Objects;
import java.util.UUID;

/**
 * Entity representing a Domain Type.
 *
 * @author Juliano Cezar Carnieletto
 */
@Getter
@Builder
@AllArgsConstructor
public class DomainType {

    private UUID id;
    private boolean active;
    private DomainTypeNameVO name;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DomainType that = (DomainType) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
