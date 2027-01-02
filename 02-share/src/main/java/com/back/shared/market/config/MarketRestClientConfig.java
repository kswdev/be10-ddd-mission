package com.back.shared.market.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class MarketRestClientConfig {

    @Bean
    public RestClient marketRestClient(
            @Value("${market-api.base-url}") String baseUrl
    ) {
        return RestClient.builder()
                .baseUrl(baseUrl + "/api/v1/market")
                .build();
    }
}
