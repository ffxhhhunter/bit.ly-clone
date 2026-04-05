package ly.bit.clone.auth.core.application.query_handler;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.auth.core.domain.entity.UserCredentials;
import ly.bit.clone.auth.core.application.exception.UserCredentialsNotFoundException;
import ly.bit.clone.auth.core.domain.repository.UserCredentialsRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetUserCredentialsByUserIdQueryHandler {
    private final UserCredentialsRepository userCredentialsRepository;

    @Transactional
    public UserCredentials handle(UUID userId) {
        return userCredentialsRepository.findByUserId(userId)
                .orElseThrow(UserCredentialsNotFoundException::new);
    }
}
