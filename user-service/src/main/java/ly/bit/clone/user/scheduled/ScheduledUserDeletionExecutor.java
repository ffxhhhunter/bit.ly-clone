package ly.bit.clone.user.scheduled;

import ly.bit.clone.user.external.ExternalAuthServiceClient;
import ly.bit.clone.user.repository.ScheduledUserDeletionRepository;
import ly.bit.clone.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ScheduledUserDeletionExecutor {
    private final ScheduledUserDeletionRepository userDeletionRepository;
    private final UserRepository userRepository;
    private final ExternalAuthServiceClient externalAuthServiceClient;

    @Transactional
    @Scheduled(fixedRate = 60000)
    public void deleteUsers() {
        userDeletionRepository.findAllByDeleteDateLessThan(Instant.now())
                .forEach(userDeletion -> {
                    UUID userId = userDeletion.getUser().getId();
                    userRepository.deleteById(userId);
                    userDeletionRepository.deleteByUser_Id(userId);
                    externalAuthServiceClient.deleteUserCredentialsByUserId(userId);
                    externalAuthServiceClient.deleteUpdateProcessesByUserId(userId);
                });
    }
}
