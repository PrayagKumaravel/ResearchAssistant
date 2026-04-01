package com.example.ResearchAssistant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.*;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient WebClient(){
        return WebClient.builder().build();
    }
}
