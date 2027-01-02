package com.back.search.app.facade;

import com.back.search.app.support.SearchPostSupport;
import com.back.search.app.usecase.SearchPostCondition;
import com.back.search.app.usecase.SearchPostCreateUseCase;
import com.back.search.app.usecase.SearchPostSyncUseCase;
import com.back.search.domain.SearchPost;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchPostFacade {

    private final SearchPostSyncUseCase searchPostSyncUseCase;
    private final SearchPostCreateUseCase searchPostCreateUseCase;
    private final SearchPostSupport searchPostSupport;

    public int syncAll(List<SearchPost> searchPosts) {
        return searchPostSyncUseCase.syncAll(searchPosts);
    }

    public void createSearchPost(SearchPost searchPost) {
        searchPostCreateUseCase.save(searchPost);
    }

    public Page<SearchPost> search(@Valid SearchPostCondition condition, Pageable pageable) {
        return searchPostSupport.searchPost(condition, pageable);
    }
}
