package com.back.search.app.usecase;

import com.back.search.domain.SearchPost;
import com.back.search.out.repository.SearchPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class SearchPostCreateUseCase {

    private final SearchPostRepository searchPostRepository;

    public SearchPost save(SearchPost searchPost) {
        return searchPostRepository.save(searchPost);
    }
}
