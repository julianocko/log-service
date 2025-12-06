// src/test/java/com/mentesatuantes/domain/exception/model/ExceptionMessageTest.java
package com.mentesatuantes.domain.exception.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ExceptionMessage record.
 */
@DisplayName("ExceptionMessage tests")
class ExceptionMessageTest {

    @Test
    @DisplayName("Given valid values when construct then accessors return the same values")
    void givenValidValues_whenConstruct_thenAccessorsReturnValues() {
        ExceptionMessage msg = new ExceptionMessage("E001", "Something went wrong", "details");

        assertEquals("E001", msg.code());
        assertEquals("Something went wrong", msg.message());
        assertEquals("details", msg.messageDetails());
    }

    @Test
    @DisplayName("Given same values then equals and hashCode are equal")
    void givenSameValues_whenEquals_thenEqualAndSameHashCode() {
        ExceptionMessage a = new ExceptionMessage("E002", "Error", "d1");
        ExceptionMessage b = new ExceptionMessage("E002", "Error", "d1");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given different values then objects are not equal")
    void givenDifferentValues_whenEquals_thenNotEqual() {
        ExceptionMessage a = new ExceptionMessage("E003", "Error A", "dA");
        ExceptionMessage b = new ExceptionMessage("E004", "Error B", "dB");

        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given null values when construct then accessors return null")
    void givenNullValues_whenConstruct_thenAccessorsReturnNull() {
        ExceptionMessage msg = new ExceptionMessage(null, null, null);

        assertNull(msg.code());
        assertNull(msg.message());
        assertNull(msg.messageDetails());
    }

    @Test
    @DisplayName("toString contains field values")
    void toStringContainsFieldValues() {
        ExceptionMessage msg = new ExceptionMessage("E005", "Msg", "Details");
        String s = msg.toString();

        assertTrue(s.contains("E005"));
        assertTrue(s.contains("Msg"));
        assertTrue(s.contains("Details"));
    }
}