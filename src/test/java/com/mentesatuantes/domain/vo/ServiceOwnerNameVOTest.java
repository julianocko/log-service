// src/test/java/com/mentesatuantes/domain/vo/ServiceOwnerNameVOTest.java
package com.mentesatuantes.domain.vo;

import com.mentesatuantes.domain.exception.LogIllegalArgumentException;
import com.mentesatuantes.domain.message.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ServiceOwnerNameVO using BDD style.
 * @author Juliano Cezar Carnieletto
 */
@DisplayName("ServiceOwnerNameVO BDD tests")
class ServiceOwnerNameVOTest {

    @Test
    @DisplayName("Given a valid name, when of is called, then it returns a ServiceOwnerNameVO with uppercase name")
    void givenValidName_whenOf_thenReturnsUppercase() {
        String input = "Juliano";

        ServiceOwnerNameVO vo = ServiceOwnerNameVO.of(input);

        assertNotNull(vo);
        assertEquals("JULIANO", vo.getName());
    }

    @Test
    @DisplayName("Given a null name, when of is called, then it throws LogIllegalArgumentException")
    void givenNullName_whenOf_thenThrowsLogIllegalArgumentException() {
        LogIllegalArgumentException ex = assertThrows(LogIllegalArgumentException.class,
                () -> ServiceOwnerNameVO.of(null));

        assertTrue(ex.getMessage().contains(ErrorMessage.SERVICE_OWNER_VO_NAME_NULL.getMessage()));
    }
}