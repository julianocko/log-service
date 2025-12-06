// java
package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.enums.LogAction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Log entity using BDD style (Given/When/Then).
 * @author Juliano Cezar Carnieletto
 */
@DisplayName("Log BDD tests")
class LogTest {

    @Test
    @DisplayName("Given two logs with the same id, when comparing, then they are equal and have same hashCode")
    void givenTwoLogsWithSameId_whenCompare_thenEqualAndSameHashCode() {
        // Given
        UUID id = UUID.randomUUID();
        Log a = Log.builder().id(id).action(LogAction.CREATE).build();
        Log b = Log.builder().id(id).action(LogAction.UPDATE).build();

        // When / Then
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(id.hashCode(), a.hashCode());
    }

    @Test
    @DisplayName("Given two logs with different ids, when comparing, then they are not equal")
    void givenTwoLogsWithDifferentIds_whenCompare_thenNotEqual() {
        // Given
        Log a = Log.builder().id(UUID.randomUUID()).build();
        Log b = Log.builder().id(UUID.randomUUID()).build();

        // When / Then
        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given two logs with null ids, when comparing, then they are equal and hashCode is zero")
    void givenTwoLogsWithNullIds_whenCompare_thenEqualAndHashCodeZero() {
        // Given
        Log a = Log.builder().id(null).build();
        Log b = Log.builder().id(null).build();

        // When / Then
        assertEquals(a, b);
        assertEquals(0, a.hashCode());
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given a log, when comparing with null or different type, then equals returns false")
    void givenLog_whenCompareWithNullOrDifferentType_thenEqualsFalse() {
        // Given
        Log a = Log.builder().id(UUID.randomUUID()).build();

        // When / Then
        assertFalse(a.equals(null));
        assertFalse(a.equals("some string"));
        assertFalse(a.equals(new Object()));
    }

    @Test
    @DisplayName("Given a log, when comparing to itself, then equals returns true")
    void givenLog_whenCompareToItself_thenEqualsTrue() {
        // Given
        Log a = Log.builder().id(UUID.randomUUID()).build();

        // When / Then
        assertEquals(a, a);
    }

    @Test
    @DisplayName("Given a log, when using setters, then getters return the set values")
    void givenLog_whenUseSetters_thenGettersReturnValues() {
        // Given
        Log log = Log.builder().build();

        // When
        UUID id = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        log.setId(id);
        log.setAction(LogAction.UPDATE);
        log.setDescription("testing description");
        log.setCreatedAt(now);

        // Then
        assertEquals(id, log.getId());
        assertEquals(LogAction.UPDATE, log.getAction());
        assertEquals("testing description", log.getDescription());
        assertEquals(now, log.getCreatedAt());
    }
}
