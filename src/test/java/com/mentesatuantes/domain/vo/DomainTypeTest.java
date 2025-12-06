package com.mentesatuantes.domain.vo;

import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import com.mentesatuantes.domain.message.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DomainTypeNameVO using BDD style.
 * @author Juliano Cezar Carnieletto
 */
@DisplayName("DomainTypeNameVO BDD tests")
class DomainTypeNameVOTest {

    @Test
    @DisplayName("Given a valid domain type name, when of is called, then it returns a DomainTypeNameVO with uppercase name")
    void givenValidName_whenOf_thenReturnsUppercase() {
        String input = "domainType";
        String expected = "DOMAINTYPE";

        DomainTypeNameVO vo = DomainTypeNameVO.of(input);

        assertNotNull(vo);
        assertEquals(expected, vo.getName());
    }

    @Test
    @DisplayName("Given a null domain type name, when of is called, then it throws LogIllegalArgumentException")
    void givenNullName_whenOf_thenThrowsLogIllegalArgumentException() {
        LogIllegalArgumentException ex = assertThrows(LogIllegalArgumentException.class,
                () -> DomainTypeNameVO.of(null));

        assertTrue(ex.getMessage().contains(ErrorMessage.DOMAIN_TYPE_VO_NAME_NULL.getMessage()));
    }
}