package com.back.boundedContext.search.in.event;

import com.back.boundedContext.search.app.facade.SearchPostFacade;
import com.back.boundedContext.search.domain.SearchPost;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class SearchEventListener {

    private final SearchPostFacade searchPostFacade;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void consumePostCreatedEvent(PostCreatedEvent event) {
        searchPostFacade.createSearchPost(new SearchPost(
                String.valueOf(event.postId()),
                event.title(),
                event.nickname()
        ));
    }
}
