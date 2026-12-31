package com.back.boundedContext.search.out.repository;

import com.back.boundedContext.search.domain.SearchPost;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface SearchPostRepository extends ElasticsearchRepository<SearchPost, String> {

    Page<SearchPost> findByTitle(@NotBlank String keyword, Pageable pageable);

    Page<SearchPost> findByTitleAndAuthorName(@NotBlank String keyword, @NotBlank String category, Pageable pageable);

    @Query("""
            {
                "match":{
                    "title": {
                        "query": "?0",
                        "fuzziness": "AUTO"
                    }
                }
            }""")
    Page<SearchPost> findByTitleFuzzy(String keyword, Pageable pageable);

    @Query("""
            {
                "match":{
                    "normalizedTitle": {
                        "query": "?0",
                        "fuzziness": "AUTO"
                    }
                }
            }""")
    Page<SearchPost> findByNormalizedTitleNameFuzzy(String keyword, Pageable pageable);
}
