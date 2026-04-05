package ly.bit.clone.auth.update_process.application.use_case.handler;

import ly.bit.clone.auth.core.domain.entity.UserCredentials;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.application.exception.EditRequestRejectedException;
import ly.bit.clone.auth.core.application.query_handler.GetUserCredentialsByUserIdQueryHandler;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import lombok.RequiredArgsConstructor;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorCode;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class VerifyPasswordHandler extends UpdateProcessHandler {
    private final GetUserCredentialsByUserIdQueryHandler getUserCredentialsByUserIdQueryHandler;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ProcessStep getType() {
        return ProcessStep.VERIFY_PASSWORD;
    }

    @Override
    @Transactional
    public UpdateProcess handle(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest) {
        if (updateProcess.getAttemptsLeft() <= 0) {
            throw new EditRequestRejectedException(HttpStatus.TOO_MANY_REQUESTS,
                    new ErrorDto(
                            updateProcess.getId(),
                            updateProcess.getProcessTypeEntity().getValue(),
                            updateProcess.getProcessStepEntity().getValue(),
                            ErrorCode.ATTEMPTS_EXCEEDED,
                            "Attempts exceeded",
                            0
                    )
            );
        }

        UserCredentials userCredentials = getUserCredentialsByUserIdQueryHandler.handle(editRequest.userId());
        if (!passwordEncoder.matches(
                editRequest.data(),
                userCredentials.getPassword()
        )) {
            updateProcess.setAttemptsLeft(updateProcess.getAttemptsLeft() - 1);

            throw new EditRequestRejectedException(HttpStatus.BAD_REQUEST,
                    new ErrorDto(
                            updateProcess.getId(),
                            updateProcess.getProcessTypeEntity().getValue(),
                            updateProcess.getProcessStepEntity().getValue(),
                            ErrorCode.ATTEMPT_FAILED,
                            "Wrong password",
                            updateProcess.getAttemptsLeft()
                    )
            );
        }

        return updateProcess;
    }
}
