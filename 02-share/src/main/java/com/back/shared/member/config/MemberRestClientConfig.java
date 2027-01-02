package com.back.shared.member.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class MemberRestClientConfig {

    @Bean
    public RestClient memberRestClient(
            @Value("${member-api.base-url}") String baseUrl
    ) {
        return RestClient.builder()
                .baseUrl(baseUrl + "/api/v1/member")
                .build();
    }
}
