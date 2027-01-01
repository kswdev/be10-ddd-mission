package com.back.boundedContext.analyzer;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.indices.analyze.AnalyzeToken;
import com.back.boundedContext.config.TestContainersConfiguration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.elasticsearch.test.autoconfigure.DataElasticsearchTest;
import org.springframework.context.annotation.Import;

import java.io.IOException;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("[슬라이스] - Post 분석기 기능 테스트")
@Import(TestContainersConfiguration.class)
@DataElasticsearchTest
public class AnalyzerTest {

    @Autowired
    private ElasticsearchClient elasticsearchClient;

    private static final String INDEX_NAME = "posts";
    private static final String KEYWORD = "삼성전자노트북 구매 가이드";

    @DisplayName("korean_index_analyzer")
    @Test
    void korean_index_analyzer_test() throws IOException {
        String result = elasticsearchClient.indices()
                .analyze(a -> a
                        .index(INDEX_NAME)
                        .analyzer("korean_index_analyzer") // 매핑의 search_analyzer 이름
                        .text(KEYWORD))
                .tokens()
                .stream()
                .map(AnalyzeToken::token)
                .collect(Collectors.joining(" "));

        assertThat(result).isEqualTo("삼성전자 삼성 전자 노트북 노트 북 구매 가이드");
    }

    @DisplayName("korean_search_analyzer")
    @Test
    void korean_search_analyzer_test() throws IOException {
        String result = elasticsearchClient.indices()
                .analyze(a -> a
                        .index(INDEX_NAME)
                        .analyzer("korean_search_analyzer") // 매핑의 search_analyzer 이름
                        .text(KEYWORD))
                .tokens()
                .stream()
                .map(AnalyzeToken::token)
                .collect(Collectors.joining(" "));

        assertThat(result).isEqualTo("삼성 전자 노트 북 구매 가이드");
    }
}
