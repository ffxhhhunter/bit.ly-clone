package ly.bit.clone.auth.update_process.application.use_case;

import ly.bit.clone.auth.update_process.domain.repository.UpdateProcessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeleteUpdateProcessUseCase {
    private final UpdateProcessRepository updateProcessRepository;

    @Transactional
    public void execute(UUID processId) {
        updateProcessRepository.deleteById(processId);
    }
}
