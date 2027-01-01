package com.back.boundedContext.search.app.support;

import com.back.boundedContext.config.TestContainersConfiguration;
import com.back.boundedContext.search.app.usecase.SearchPostCondition;
import com.back.boundedContext.search.app.usecase.SearchPostCreateUseCase;
import com.back.boundedContext.search.domain.SearchPost;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.elasticsearch.test.autoconfigure.DataElasticsearchTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("[슬라이스] - 게시글 검색 테스트")
@Import(value = {
        SearchPostSupport.class,
        TestContainersConfiguration.class,
        SearchPostCreateUseCase.class
})
@DataElasticsearchTest
class SearchPostSupportTest {


    @Autowired
    private SearchPostCreateUseCase searchPostCreateUseCase;

    @Autowired
    private SearchPostSupport searchPostSupport;

    private SearchPost targetPost;

    @BeforeEach
    void setup() {
        targetPost = new SearchPost("0", "삼성전자노트북 구매 가이드", "김선원");
        searchPostCreateUseCase.save(targetPost);
    }

    @DisplayName("노트북으로 검색하면 삼성전자노트북 구매 가이드가 검색되어야 한다.")
    @Test
    void when_search_title_notebook_then_return_samsung_notebook_guide() {
        //given
        SearchPostCondition postCommand = new SearchPostCondition("노트북");
        Pageable pageable = PageRequest.of(0, 5);

        //when
        Page<SearchPost> searched = searchPostSupport.searchPost(postCommand, pageable);

        //then
        assertThat(searched.stream().map(SearchPost::getTitle).toList())
                .containsExactly(targetPost.getTitle());
    }
}