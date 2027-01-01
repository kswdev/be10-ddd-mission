package com.back.boundedContext.search.app.facade;

import com.back.boundedContext.search.app.usecase.SearchPostCreateUseCase;
import com.back.boundedContext.search.app.usecase.SearchPostSyncUseCase;
import com.back.boundedContext.search.domain.SearchPost;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchPostFacade {

    private final SearchPostSyncUseCase searchPostSyncUseCase;
    private final SearchPostCreateUseCase searchPostCreateUseCase;

    public int syncAll(List<SearchPost> searchPosts) {
        return searchPostSyncUseCase.syncAll(searchPosts);
    }

    public void createSearchPost(SearchPost searchPost) {
        searchPostCreateUseCase.save(searchPost);
    }
}
