// java
package com.mentesatuantes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DisplayName("Application context tests")
class ApplicationTest {

    @Autowired
    private ApplicationContext context;

    @Test
    @DisplayName("Contexto do Spring carrega sem erros")
    void contextLoads() {
        assertNotNull(context, "ApplicationContext should be created");
        // Verifica que a classe Application está registrada no contexto
        assertNotNull(context.getBean(Application.class), "Application bean should be present");
    }
}