package ly.bit.clone.auth.update_process.application.use_case;

import ly.bit.clone.auth.core.infrastructure.config.AuthServiceProperties;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.CreateUpdateProcessRequest;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStatus;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.domain.repository.UpdateProcessRepository;
import ly.bit.clone.auth.update_process.application.util.UpdateProcessValidator;
import ly.bit.clone.auth.update_process.application.query_handler.GetProcessStatusEntityQueryHandler;
import ly.bit.clone.auth.update_process.application.query_handler.GetProcessStepEntityQueryHandler;
import ly.bit.clone.auth.update_process.application.query_handler.GetProcessTypeEntityQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class CreateUpdateProcessUseCase {
    private final AuthServiceProperties authServiceProperties;
    private final UpdateProcessRepository updateProcessRepository;
    private final UpdateProcessValidator updateProcessValidator;
    private final GetProcessStatusEntityQueryHandler getProcessStatusEntityQueryHandler;
    private final GetProcessTypeEntityQueryHandler getProcessTypeEntityQueryHandler;
    private final GetProcessStepEntityQueryHandler getProcessStepEntityQueryHandler;

    @Transactional
    public UpdateProcess execute(CreateUpdateProcessRequest createRequest) {
        updateProcessValidator.verifyNotStarted(createRequest);

        UpdateProcess updateProcess = UpdateProcess.builder()
                .processStatusEntity(getProcessStatusEntityQueryHandler.getByValue(ProcessStatus.CREATED))
                .processTypeEntity(getProcessTypeEntityQueryHandler.getByValue(createRequest.processType()))
                .processStepEntity(getProcessStepEntityQueryHandler.getByValue(createRequest.processStep()))
                .userId(createRequest.userId())
                .expiresAt(Instant.now().plus(authServiceProperties.getUpdateCredentials().getExpiresAfter()))
                .build();

        return updateProcessRepository.save(updateProcess);
    }
}
