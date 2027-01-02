package com.back.search;

import com.back.shared.post.config.PostRestClientConfig;
import com.back.shared.post.out.PostApiClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import({PostApiClient.class, PostRestClientConfig.class})
public class SearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(SearchApplication.class, args);
    }

}
