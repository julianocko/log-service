// src/test/java/com/mentesatuantes/domain/entity/ServiceOwnerTest.java
package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.vo.ServiceOwnerNameVO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ServiceOwner using BDD style.
 * @author Juliano Cezar Carnieletto
 */
@DisplayName("ServiceOwner BDD tests")
class ServiceOwnerTest {

    @Test
    @DisplayName("Given two ServiceOwner with same id, when equals is called, then they are equal and have same hashCode")
    void givenSameId_whenEquals_thenEqualAndSameHashCode() {
        UUID id = UUID.randomUUID();

        ServiceOwner a = ServiceOwner.builder()
                .id(id)
                .active(true)
                .name(ServiceOwnerNameVO.of("ownerA"))
                .createdAt(LocalDateTime.now())
                .build();

        ServiceOwner b = ServiceOwner.builder()
                .id(id)
                .active(false)
                .name(ServiceOwnerNameVO.of("ownerB"))
                .createdAt(LocalDateTime.now().plusDays(1))
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given two ServiceOwner with different ids, when equals is called, then they are not equal")
    void givenDifferentId_whenEquals_thenNotEqual() {
        ServiceOwner a = ServiceOwner.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(ServiceOwnerNameVO.of("ownerA"))
                .createdAt(LocalDateTime.now())
                .build();

        ServiceOwner b = ServiceOwner.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(ServiceOwnerNameVO.of("ownerA"))
                .createdAt(LocalDateTime.now())
                .build();

        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given two ServiceOwner with null ids, when equals is called, then they are equal and have same hashCode")
    void givenNullIds_whenEquals_thenEqualAndSameHashCode() {
        ServiceOwner a = ServiceOwner.builder()
                .id(null)
                .active(true)
                .name(ServiceOwnerNameVO.of("ownerA"))
                .createdAt(LocalDateTime.now())
                .build();

        ServiceOwner b = ServiceOwner.builder()
                .id(null)
                .active(false)
                .name(ServiceOwnerNameVO.of("ownerB"))
                .createdAt(LocalDateTime.now())
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given a ServiceOwner, when compared to null or different class, then equals returns false")
    void givenServiceOwner_whenComparedToNullOrDifferentClass_thenEqualsFalse() {
        ServiceOwner a = ServiceOwner.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(ServiceOwnerNameVO.of("owner"))
                .createdAt(LocalDateTime.now())
                .build();

        assertFalse(a.equals(null));
        assertFalse(a.equals("some string"));
    }
}