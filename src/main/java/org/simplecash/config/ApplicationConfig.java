package org.simplecash.config;

import org.simplecash.application.port.in.ClientUseCase;
import org.simplecash.application.port.in.CompteUseCase;
import org.simplecash.application.port.in.ConseillerUseCase;
import org.simplecash.application.port.out.ClientPort;
import org.simplecash.application.port.out.ComptePort;
import org.simplecash.application.port.out.ConseillerPort;
import org.simplecash.application.service.ClientService;
import org.simplecash.application.service.CompteService;
import org.simplecash.application.service.ConseillerService;
import org.simplecash.mapper.ClientMapper;
import org.simplecash.mapper.CompteMapper;
import org.simplecash.mapper.ConseillerMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public ClientUseCase clientUseCase(ClientPort clientPort, ConseillerPort conseillerPort, ClientMapper mapper) {
        return new ClientService(clientPort, conseillerPort, mapper);
    }

    @Bean
    public CompteUseCase compteUseCase(ComptePort comptePort, CompteMapper mapper) {
        return new CompteService(comptePort, mapper);
    }

    @Bean
    public ConseillerUseCase conseillerUseCase(ConseillerPort conseillerPort, ConseillerMapper mapper) {
        return new ConseillerService(conseillerPort, mapper);
    }
}
