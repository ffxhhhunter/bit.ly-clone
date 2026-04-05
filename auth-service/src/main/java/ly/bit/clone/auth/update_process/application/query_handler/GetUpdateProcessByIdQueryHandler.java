package ly.bit.clone.auth.update_process.application.query_handler;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.application.exception.UpdateProcessNotFoundException;
import ly.bit.clone.auth.update_process.domain.repository.UpdateProcessRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetUpdateProcessByIdQueryHandler {
    private final UpdateProcessRepository updateProcessRepository;

    @Transactional
    public UpdateProcess handle(UUID processId) {
        return updateProcessRepository.findById(processId)
                .orElseThrow(UpdateProcessNotFoundException::new);
    }
}
