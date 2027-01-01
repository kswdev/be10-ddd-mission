package com.back.boundedContext.search.in;

import com.back.boundedContext.search.app.facade.SearchPostFacade;
import com.back.boundedContext.search.domain.SearchPost;
import com.back.shared.post.out.PostApiClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Component
public class SearchPostInitData {

    private final SearchPostInitData self;
    private final PostApiClient postApiClient;
    private final SearchPostFacade searchPostFacade;

    public SearchPostInitData(
            @Lazy SearchPostInitData self,
            PostApiClient postApiClient,
            SearchPostFacade searchPostFacade
    ) {
        this.self = self;
        this.postApiClient = postApiClient;
        this.searchPostFacade = searchPostFacade;
    }

    @Bean
    @Order(3)
    ApplicationRunner searchPostInitDataApplicationRunner() {
        return args -> {
            self.syncSearchPost();
        };
    }

    @Transactional
    public void syncSearchPost() {
        List<SearchPost> searchPosts = postApiClient.getPostsAll().stream()
                .map(post -> new SearchPost(String.valueOf(post.getId()), post.getTitle(), post.getAuthorName()))
                .toList();

        int requestedCount = searchPosts.size();
        int syncedCount = searchPostFacade.syncAll(searchPosts);

        if (syncedCount == requestedCount) {
            log.info("게시글 검색 동기화 완료: {}건", syncedCount);
        } else {
            log.warn("게시글 검색 동기화 건수 불일치: 요청 {}건, 성공 {}건", requestedCount, syncedCount);
        }
    }

}
