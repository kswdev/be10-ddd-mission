package com.back.search.in;

import com.back.search.app.facade.SearchPostFacade;
import com.back.search.app.usecase.SearchPostCreateUseCase;
import com.back.search.app.usecase.SearchPostSyncUseCase;
import com.back.search.config.TestContainersConfiguration;
import com.back.search.in.event.SearchEventListener;
import com.back.search.out.repository.SearchPostRepository;
import com.back.shared.post.event.PostCreatedEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.elasticsearch.test.autoconfigure.DataElasticsearchTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@DataElasticsearchTest
@Import({
        SearchPostFacade.class,
        SearchEventListener.class,
        SearchPostSyncUseCase.class,
        SearchPostCreateUseCase.class,
        TestContainersConfiguration.class
})
@DisplayName("[슬라이스] SearchEventListener")
class SearchEventListenerTest {

    @Autowired
    private SearchEventListener searchEventListener;

    @Autowired
    private SearchPostRepository searchPostRepository;

    @BeforeEach
    void setUp() {
        searchPostRepository.deleteAll();
    }

    @DisplayName("PostCreatedEvent를 받으면 SearchPost를 저장한다")
    @Test
    void consumePostCreatedEvent_savesSearchPost() {
        //given
        PostCreatedEvent event = new PostCreatedEvent(1, "새로운 포스트 타이틀", 1000, "포스트 멤버 닉네임");

        //when
        searchEventListener.consumePostCreatedEvent(event);

        //then
        assertThat(searchPostRepository.findById("1"))
                .isPresent()
                .get()
                .satisfies(searchPost -> {
                    assertThat(searchPost.getTitle()).isEqualTo("새로운 포스트 타이틀");
                    assertThat(searchPost.getAuthorName()).isEqualTo("포스트 멤버 닉네임");
                });
    }
}
