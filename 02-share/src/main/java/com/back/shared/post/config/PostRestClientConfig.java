package com.back.shared.post.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class PostRestClientConfig {

    @Bean
    public RestClient postRestClient(
            @Value("${post-api.base-url}") String baseUrl
    ) {
        return RestClient.builder()
                .baseUrl(baseUrl + "/api/v1/post")
                .build();
    }
}
