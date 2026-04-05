package ly.bit.clone.auth.update_process.infrastructure.scheduled;

import ly.bit.clone.auth.update_process.domain.repository.UpdateProcessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
@Transactional
@RequiredArgsConstructor
public class CredentialsUpdateCleaner {
    private final UpdateProcessRepository updateProcessRepository;

    @Scheduled(fixedDelay = 60000)
    public void cleanExpiredUpdateProcesses() {
        updateProcessRepository.findAllByExpiresAtLessThan(Instant.now())
                .forEach(updateProcessRepository::delete);
    }
}
