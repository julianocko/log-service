// java
package com.mentesatuantes.domain.exception.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ExceptionResponse tests")
class ExceptionResponseTest {

    @Test
    @DisplayName("Given valid values when build then accessors return the same values")
    void givenValidValues_whenBuild_thenAccessorsReturnValues() {
        LocalDateTime ts = LocalDateTime.now();
        ExceptionMessage m1 = new ExceptionMessage("E1", "msg1", "d1");
        ExceptionMessage m2 = new ExceptionMessage("E2", "msg2", "d2");
        List<ExceptionMessage> errors = List.of(m1, m2);

        ExceptionResponse resp = ExceptionResponse.builder()
                .timestamp(ts)
                .errors(errors)
                .build();

        assertEquals(ts, resp.timestamp());
        assertEquals(errors, resp.errors());
    }

    @Test
    @DisplayName("Given same values then equals and hashCode are equal")
    void givenSameValues_whenEquals_thenEqualAndSameHashCode() {
        LocalDateTime ts = LocalDateTime.now();
        ExceptionMessage m1 = new ExceptionMessage("E1", "msg1", "d1");
        ExceptionMessage m2 = new ExceptionMessage("E2", "msg2", "d2");

        ExceptionResponse a = ExceptionResponse.builder()
                .timestamp(ts)
                .errors(List.of(m1, m2))
                .build();

        ExceptionResponse b = ExceptionResponse.builder()
                .timestamp(ts)
                .errors(Arrays.asList(m1, m2)) // different list implementation but equal content
                .build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("Given different values then objects are not equal")
    void givenDifferentValues_whenEquals_thenNotEqual() {
        LocalDateTime ts = LocalDateTime.now();
        ExceptionMessage m1 = new ExceptionMessage("E1", "msg1", "d1");

        ExceptionResponse a = ExceptionResponse.builder()
                .timestamp(ts)
                .errors(List.of(m1))
                .build();

        ExceptionResponse b = ExceptionResponse.builder()
                .timestamp(ts.plusSeconds(1))
                .errors(List.of())
                .build();

        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("Given null values when build then accessors return null")
    void givenNullValues_whenBuild_thenAccessorsReturnNull() {
        ExceptionResponse resp = ExceptionResponse.builder()
                .timestamp(null)
                .errors(null)
                .build();

        assertNull(resp.timestamp());
        assertNull(resp.errors());
    }

    @Test
    @DisplayName("toString contains field values")
    void toStringContainsFieldValues() {
        LocalDateTime ts = LocalDateTime.of(2025, 1, 1, 12, 0);
        ExceptionMessage m = new ExceptionMessage("E99", "Some message", "details");

        ExceptionResponse resp = ExceptionResponse.builder()
                .timestamp(ts)
                .errors(List.of(m))
                .build();

        String s = resp.toString();
        assertTrue(s.contains("E99"));
        assertTrue(s.contains("Some message"));
        assertTrue(s.contains("details"));
        assertTrue(s.contains("2025")); // verifica presença do timestamp
    }
}