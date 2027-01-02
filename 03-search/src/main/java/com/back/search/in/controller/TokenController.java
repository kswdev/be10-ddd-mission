package com.back.search.in.controller;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.indices.analyze.AnalyzeToken;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class TokenController {
    private final ElasticsearchClient elasticsearchClient;

    @GetMapping("/api/v1/search/tokens")
    public List<String> tokens(@RequestParam String text) throws IOException {
        return elasticsearchClient.indices()
                .analyze(a -> a.index("products").field("name").text(text))
                .tokens()
                .stream()
                .map(AnalyzeToken::token)
                .toList();
    }
}
