package com.back.boundedContext.search.app.usecase;

import com.back.boundedContext.search.domain.SearchPost;
import com.back.boundedContext.search.out.repository.SearchPostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SearchPostSyncUseCase {

    private final SearchPostRepository searchPostRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    public int syncAll(List<SearchPost> searchPosts) {
        IndexOperations indexOps = elasticsearchOperations.indexOps(SearchPost.class);
        indexOps.delete();
        indexOps.createWithMapping();

        searchPostRepository.saveAll(searchPosts);

        log.debug("[syncAll] saved searchPosts count = {}", searchPosts.size());
        return searchPosts.size();
    }
}
