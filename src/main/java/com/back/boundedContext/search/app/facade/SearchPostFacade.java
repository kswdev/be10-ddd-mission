package com.back.boundedContext.search.app.facade;

import com.back.boundedContext.search.app.usecase.SearchPostCreateUseCase;
import com.back.boundedContext.search.domain.SearchPost;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SearchPostFacade {

    private final SearchPostCreateUseCase searchPostCreateUseCase;

    public void createSearchPost(SearchPost searchPost) {
        searchPostCreateUseCase.save(searchPost);
    }
}
