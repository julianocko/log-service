package com.mentesatuantes.domain.entity;

import com.mentesatuantes.domain.enums.LogAction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("LogError tests")
class LogErrorTest {

    @Test
    @DisplayName("Given all-args constructor, when created, then error fields are set")
    void givenAllArgsConstructor_whenCreate_thenErrorFieldsSet() {
        // Given / When
        LogError e = new LogError("exceptionStack", "errCode", "errMessage", "errDetails");

        // Then
        assertEquals("errMessage", e.getErrorMessage());
        assertEquals("errCode", e.getErrorCode());
        assertEquals("errDetails", e.getErrorDetails());
        assertEquals("exceptionStack", e.getException());
    }

    @Test
    @DisplayName("Given no-arg constructor, when using setters, then getters return values")
    void givenNoArg_whenUseSetters_thenGettersReturnValues() {
        // Given
        LogError e = new LogError();

        // When
        UUID id = UUID.randomUUID();
        e.setId(id);
        e.setAction(LogAction.UPDATE);
        e.setErrorMessage("msg");
        e.setErrorCode("code");
        e.setErrorDetails("details");
        e.setException("ex");

        // Then
        assertEquals(id, e.getId());
        assertEquals(LogAction.UPDATE, e.getAction());
        assertEquals("msg", e.getErrorMessage());
        assertEquals("code", e.getErrorCode());
        assertEquals("details", e.getErrorDetails());
        assertEquals("ex", e.getException());
    }

    @Test
    @DisplayName("Given two LogError with same id, when comparing, then equal and same hashCode")
    void givenTwoLogErrorWithSameId_whenCompare_thenEqualAndSameHashCode() {
        // Given
        UUID id = UUID.randomUUID();
        LogError a = new LogError();
        LogError b = new LogError();
        a.setId(id);
        b.setId(id);

        // When / Then
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(id.hashCode(), a.hashCode());
    }

    @Test
    @DisplayName("Given two LogError with different ids, when comparing, then not equal")
    void givenTwoLogErrorWithDifferentIds_whenCompare_thenNotEqual() {
        // Given
        LogError a = new LogError();
        LogError b = new LogError();
        a.setId(UUID.randomUUID());
        b.setId(UUID.randomUUID());

        // When / Then
        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given two LogError with null ids, when comparing, then equal and hashCode is zero")
    void givenTwoLogErrorWithNullIds_whenCompare_thenEqualAndHashCodeZero() {
        // Given
        LogError a = new LogError();
        LogError b = new LogError();

        // When / Then
        assertEquals(a, b);
        assertEquals(0, a.hashCode());
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given a LogError, when comparing with null or different type, then equals returns false")
    void givenLogError_whenCompareWithNullOrDifferentType_thenEqualsFalse() {
        // Given
        LogError e = new LogError();
        e.setId(UUID.randomUUID());

        // When / Then
        assertFalse(e.equals(null));
        assertFalse(e.equals("some string"));
        assertFalse(e.equals(new Object()));
    }

    @Test
    @DisplayName("Given a LogError, when comparing to itself, then equals returns true")
    void givenLogError_whenCompareToItself_thenEqualsTrue() {
        // Given
        LogError a = new LogError();
        a.setId(UUID.randomUUID());

        // When / Then
        assertEquals(a, a);
    }
}