// java
package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.enums.LogTypes;
import com.mentesatuantes.domain.vo.DomainTypeNameVO;
import com.mentesatuantes.domain.vo.ServiceOwnerNameVO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Log using BDD style.
 * @author Juliano Cezar Carnieletto
 */
@DisplayName("Log BDD tests")
class LogTest {

    @Test
    @DisplayName("Given two Logs with same id, when equals is called, then they are equal and have same hashCode")
    void givenSameId_whenEquals_thenEqualAndSameHashCode() {
        UUID id = UUID.randomUUID();

        ServiceOwner ownerA = ServiceOwner.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(ServiceOwnerNameVO.of("ownerA"))
                .createdAt(LocalDateTime.now())
                .build();

        DomainType domainA = DomainType.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(DomainTypeNameVO.of("domainA"))
                .build();

        Log a = Log.builder()
                .id(id)
                .transactionId(UUID.randomUUID())
                .domainId(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .serviceOwner(ownerA)
                .domainType(domainA)
                .type(LogTypes.CREATE)
                .oldDomain("old")
                .newDomain("new")
                .description("desc A")
                .createdAt(LocalDateTime.now())
                .build();

        // different other fields but same id
        ServiceOwner ownerB = ServiceOwner.builder()
                .id(UUID.randomUUID())
                .active(false)
                .name(ServiceOwnerNameVO.of("ownerB"))
                .createdAt(LocalDateTime.now())
                .build();

        DomainType domainB = DomainType.builder()
                .id(UUID.randomUUID())
                .active(false)
                .name(DomainTypeNameVO.of("domainB"))
                .build();

        Log b = Log.builder()
                .id(id)
                .transactionId(UUID.randomUUID())
                .domainId(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .serviceOwner(ownerB)
                .domainType(domainB)
                .type(LogTypes.DELETE)
                .oldDomain("x")
                .newDomain("y")
                .description("desc B")
                .createdAt(LocalDateTime.now())
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given two Logs with different ids, when equals is called, then they are not equal")
    void givenDifferentId_whenEquals_thenNotEqual() {
        Log a = Log.builder()
                .id(UUID.randomUUID())
                .type(LogTypes.CREATE)
                .build();

        Log b = Log.builder()
                .id(UUID.randomUUID())
                .type(LogTypes.CREATE)
                .build();

        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given two Logs with null ids, when equals is called, then they are equal and have same hashCode")
    void givenNullIds_whenEquals_thenEqualAndSameHashCode() {
        Log a = Log.builder()
                .id(null)
                .type(LogTypes.UPDATE)
                .build();

        Log b = Log.builder()
                .id(null)
                .type(LogTypes.UPDATE_ERROR)
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given a Log, when compared to null or different class, then equals returns false")
    void givenLog_whenComparedToNullOrDifferentClass_thenEqualsFalse() {
        Log a = Log.builder()
                .id(UUID.randomUUID())
                .type(LogTypes.DELETE)
                .build();

        assertFalse(a.equals(null));
        assertFalse(a.equals("some string"));
    }

    @Test
    @DisplayName("Given a Log built with all fields set, when getters are called, then they return the provided values")
    void givenBuilder_whenAllFieldsSet_thenGettersReturnValues() {
        UUID id = UUID.randomUUID();
        UUID tx = UUID.randomUUID();
        UUID domainId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        LocalDateTime created = LocalDateTime.now();

        ServiceOwner owner = ServiceOwner.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(ServiceOwnerNameVO.of("owner"))
                .createdAt(created)
                .build();

        DomainType domain = DomainType.builder()
                .id(UUID.randomUUID())
                .active(true)
                .name(DomainTypeNameVO.of("domain"))
                .build();

        Log log = Log.builder()
                .id(id)
                .transactionId(tx)
                .domainId(domainId)
                .userId(userId)
                .serviceOwner(owner)
                .domainType(domain)
                .type(LogTypes.CREATE_ERROR)
                .oldDomain("{\"a\":1}")
                .newDomain("{\"a\":2}")
                .description("test description")
                .exception("ex")
                .errorCode("E01")
                .errorMessage("msg")
                .errorDetails("details")
                .createdAt(created)
                .build();

        assertEquals(id, log.getId());
        assertEquals(tx, log.getTransactionId());
        assertEquals(domainId, log.getDomainId());
        assertEquals(userId, log.getUserId());
        assertEquals(owner, log.getServiceOwner());
        assertEquals(domain, log.getDomainType());
        assertEquals(LogTypes.CREATE_ERROR, log.getType());
        assertEquals("{\"a\":1}", log.getOldDomain());
        assertEquals("{\"a\":2}", log.getNewDomain());
        assertEquals("test description", log.getDescription());
        assertEquals("ex", log.getException());
        assertEquals("E01", log.getErrorCode());
        assertEquals("msg", log.getErrorMessage());
        assertEquals("details", log.getErrorDetails());
        assertEquals(created, log.getCreatedAt());
    }
}