package com.back.search.in.event;

import com.back.search.app.facade.SearchPostFacade;
import com.back.search.domain.SearchPost;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class SearchEventListener {

    private final SearchPostFacade searchPostFacade;

    @Transactional()
    @KafkaListener(topics = "PostCreatedEvent", groupId = "search-post-sync")
    public void consumePostCreatedEvent(PostCreatedEvent event) {
        searchPostFacade.createSearchPost(new SearchPost(
                String.valueOf(event.postId()),
                event.title(),
                event.nickname()
        ));
    }
}
