// java
package com.mentesatuantes.domain.exception.handler;

import com.mentesatuantes.domain.exception.LogException;
import com.mentesatuantes.domain.exception.model.ExceptionMessage;
import com.mentesatuantes.domain.exception.model.ExceptionResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.WebRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("CustomExceptionHandler tests")
class CustomExceptionHandlerTest {

    private final CustomExceptionHandler handler = new CustomExceptionHandler();

    @Test
    @DisplayName("handleMethodArgumentNotValid should return BAD_REQUEST with mapped validation errors")
    void givenValidationErrors_whenHandleMethodArgumentNotValid_thenReturnBadRequestWithErrors() {
        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        BindingResult bindingResult = mock(BindingResult.class);

        List<FieldError> fieldErrors = List.of(
                new FieldError("obj", "field1", "must not be null"),
                new FieldError("obj", "field2", "size must be between 1 and 10")
        );

        when(bindingResult.getFieldErrors()).thenReturn(fieldErrors);
        when(ex.getBindingResult()).thenReturn(bindingResult);

        HttpHeaders headers = new HttpHeaders();
        HttpStatusCode status = HttpStatus.BAD_REQUEST;
        WebRequest req = mock(WebRequest.class);

        var response = handler.handleMethodArgumentNotValid(ex, headers, status, req);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof ExceptionResponse);

        ExceptionResponse body = (ExceptionResponse) response.getBody();
        assertNotNull(body.timestamp());
        assertEquals(2, body.errors().size());

        ExceptionMessage e1 = body.errors().get(0);
        ExceptionMessage e2 = body.errors().get(1);

        assertEquals("VAL-001", e1.code());
        assertEquals("must not be null", e1.message());

        assertEquals("VAL-001", e2.code());
        assertEquals("size must be between 1 and 10", e2.message());
    }

    @Test
    @DisplayName("handleAllException should return INTERNAL_SERVER_ERROR with GEN-001 and exception message")
    void givenGenericException_whenHandleAllException_thenReturnInternalServerError() {
        RuntimeException ex = new RuntimeException("generic error");
        WebRequest req = mock(WebRequest.class);

        var response = handler.handleAllException(ex, req);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof ExceptionResponse);

        ExceptionResponse body = (ExceptionResponse) response.getBody();
        assertEquals(1, body.errors().size());
        ExceptionMessage msg = body.errors().get(0);

        assertEquals("GEN-001", msg.code());
        assertEquals("generic error", msg.message());
        assertNull(msg.messageDetails());
    }

    @Test
    @DisplayName("logException should log and return the exception data with proper status")
    void givenLogException_whenLogException_thenReturnConfiguredStatusAndMessage() {
        LogException ex = new LogException("svc", "CODE-01", "bad things", "details here", HttpStatus.BAD_REQUEST);
        WebRequest req = mock(WebRequest.class);

        var response = handler.logException(ex, req);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof ExceptionResponse);

        ExceptionResponse body = (ExceptionResponse) response.getBody();
        assertEquals(1, body.errors().size());
        ExceptionMessage msg = body.errors().get(0);

        assertEquals("CODE-01", msg.code());
        assertEquals("bad things", msg.message());
        assertEquals("details here", msg.messageDetails());
    }
}