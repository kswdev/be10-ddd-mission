package com.back.boundedContext.post.app.usecase;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.repository.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.out.MemberApiClient;
import com.back.shared.post.event.PostCreatedEvent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@DisplayName("[단위] PostWriteUseCase")
class PostWriteUseCaseTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private EventPublisher eventPublisher;

    @Mock
    private MemberApiClient memberApiClient;

    @InjectMocks
    private PostWriteUseCase postWriteUseCase;

    @DisplayName("글을 쓰면 PostCreatedEvent를 발행한다")
    @Test
    void write_publishesPostCreatedEvent() {
        //given
        PostMember author = PostMember.of(
                new MemberDto(1000, "user1", "닉네임", 0, LocalDateTime.now(), LocalDateTime.now())
        );

        given(memberApiClient.getRandomSecureTip()).willReturn("테스트 보안 팁");
        given(postRepository.save(any(Post.class))).willAnswer(invocation -> invocation.getArgument(0));

        //when
        postWriteUseCase.write(author, "새로운 포스트 타이틀", "새로운 포스트 내용");

        //then
        verify(eventPublisher).publish(any(PostCreatedEvent.class));
    }
}
