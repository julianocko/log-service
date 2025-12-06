package com.mentesatuantes.domain.vo;

import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for NameVO using BDD style.
 * @author Juliano Cezar Carnieletto
 */
@DisplayName("NameVO BDD tests")
class NameVOTest {

    @Test
    @DisplayName("Given a valid name, when uppercaseName is called, then it returns the uppercase name")
    void givenValidName_whenUppercaseName_thenReturnsUppercase() {
        String input = "Juliano";
        String expected = "JULIANO";

        String result = NameVO.uppercaseName(input);

        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Given a null name, when uppercaseName is called, then it throws LogIllegalArgumentException")
    void givenNullName_whenUppercaseName_thenThrowsLogIllegalArgumentException() {
        assertThrows(LogIllegalArgumentException.class, () -> NameVO.uppercaseName(null));
    }
}