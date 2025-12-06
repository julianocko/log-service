package com.mentesatuantes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.mockito.Mockito.mock;

@DisplayName("Application main method tests")
class ApplicationMainTest {

    @Test
    @DisplayName("main should call SpringApplication.run")
    void whenMain_thenSpringApplicationRunCalled() {
        String[] args = new String[0];

        ConfigurableApplicationContext ctx = mock(ConfigurableApplicationContext.class);

        try (MockedStatic<SpringApplication> mocked = Mockito.mockStatic(SpringApplication.class)) {
            mocked.when(() -> SpringApplication.run(Application.class, args)).thenReturn(ctx);

            // chama o main — a chamada a SpringApplication.run será interceptada pelo mock
            Application.main(args);

            // verifica que run foi chamado com os parâmetros esperados
            mocked.verify(() -> SpringApplication.run(Application.class, args));
        }
    }
}