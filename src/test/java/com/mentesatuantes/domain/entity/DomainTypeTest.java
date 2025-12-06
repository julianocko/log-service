// src/test/java/com/mentesatuantes/domain/entity/DomainTypeTest.java
package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.vo.DomainTypeNameVO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DomainType using BDD style.
 */
@DisplayName("DomainType BDD tests")
class DomainTypeTest {

    @Test
    @DisplayName("Given two DomainType with same id, when equals is called, then they are equal and have same hashCode")
    void givenSameId_whenEquals_thenEqualAndSameHashCode() {
        UUID id = UUID.randomUUID();
        DomainType a = DomainType.builder()
                .id(id)
                .active(true)
                .name(DomainTypeNameVO.of("domain"))
                .build();

        DomainType b = DomainType.builder()
                .id(id)
                .active(false)
                .name(DomainTypeNameVO.of("other"))
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given two DomainType with different ids, when equals is called, then they are not equal")
    void givenDifferentId_whenEquals_thenNotEqual() {
        DomainType a = DomainType.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(DomainTypeNameVO.of("domain"))
                .build();

        DomainType b = DomainType.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(DomainTypeNameVO.of("domain"))
                .build();

        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given two DomainType with null ids, when equals is called, then they are equal and have same hashCode")
    void givenNullIds_whenEquals_thenEqualAndSameHashCode() {
        DomainType a = DomainType.builder()
                .id(null)
                .active(true)
                .name(DomainTypeNameVO.of("domain"))
                .build();

        DomainType b = DomainType.builder()
                .id(null)
                .active(false)
                .name(DomainTypeNameVO.of("other"))
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given a DomainType, when compared to null or different class, then equals returns false")
    void givenDomainType_whenComparedToNullOrDifferentClass_thenEqualsFalse() {
        DomainType a = DomainType.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(DomainTypeNameVO.of("domain"))
                .build();

        assertFalse(a.equals(null));
        assertFalse(a.equals("some string"));
    }
}