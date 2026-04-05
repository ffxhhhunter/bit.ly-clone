package ly.bit.clone.auth.update_process.application.use_case.handler;

import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorCode;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorDto;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.application.exception.EditRequestRejectedException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class VerifyEmailCodeHandler extends UpdateProcessHandler {
    @Override
    public ProcessStep getType() {
        return ProcessStep.VERIFY_EMAIL_CODE;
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

        if (!updateProcess.getSentEmailCode().equals(editRequest.data())) {
            updateProcess.setAttemptsLeft(updateProcess.getAttemptsLeft() - 1);

            throw new EditRequestRejectedException(HttpStatus.BAD_REQUEST,
                    new ErrorDto(
                            updateProcess.getId(),
                            updateProcess.getProcessTypeEntity().getValue(),
                            updateProcess.getProcessStepEntity().getValue(),
                            ErrorCode.ATTEMPT_FAILED,
                            "Wrong email code",
                            updateProcess.getAttemptsLeft()
                    )
            );
        }

        return updateProcess;
    }
}
