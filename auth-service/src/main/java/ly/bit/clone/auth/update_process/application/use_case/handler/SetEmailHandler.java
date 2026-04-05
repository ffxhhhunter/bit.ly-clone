package ly.bit.clone.auth.update_process.application.use_case.handler;

import ly.bit.clone.auth.core.application.query_handler.GetUserCredentialsByUserIdQueryHandler;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.core.domain.entity.UserCredentials;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.core.domain.repository.UserCredentialsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class SetEmailHandler extends UpdateProcessHandler {
    private final GetUserCredentialsByUserIdQueryHandler getUserCredentialsByUserIdQueryHandler;
    private final UserCredentialsRepository userCredentialsRepository;

    @Override
    public ProcessStep getType() {
        return ProcessStep.SET_EMAIL;
    }

    @Override
    @Transactional
    public UpdateProcess handle(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest) {
        UserCredentials userCredentials = getUserCredentialsByUserIdQueryHandler.handle(editRequest.userId());
        userCredentials.setEmail(editRequest.data());
        userCredentialsRepository.save(userCredentials);
        return updateProcess;
    }
}
