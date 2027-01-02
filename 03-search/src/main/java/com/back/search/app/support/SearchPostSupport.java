package com.back.search.app.support;

import com.back.search.app.usecase.SearchPostCondition;
import com.back.search.domain.SearchPost;
import com.back.search.out.repository.SearchPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class SearchPostSupport {

    private final SearchPostRepository postRepository;

    public Page<SearchPost> searchPost(SearchPostCondition postCondition, Pageable pageable) {
        return postRepository.findByTitle(postCondition.keyword(), pageable);
    }
}
