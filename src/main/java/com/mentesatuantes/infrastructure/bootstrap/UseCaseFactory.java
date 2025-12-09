package com.mentesatuantes.infrastructure.bootstrap;

import com.mentesatuantes.application.usecase.CreateLogUseCase;
import com.mentesatuantes.domain.repository.FindDomainType;
import com.mentesatuantes.domain.repository.FindServiceOwner;
import com.mentesatuantes.domain.repository.InsertLog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Factory class for creating use case beans.
 *
 * @author Juliano Cezar Carnieletto
 */
@Configuration
public class UseCaseFactory {

    @Bean
    public CreateLogUseCase createLogUseCase(FindServiceOwner findServiceOwner,
                                             FindDomainType findDomainType,
                                             InsertLog insertLog) {
        return new CreateLogUseCase(findServiceOwner, findDomainType, insertLog);
    }

}