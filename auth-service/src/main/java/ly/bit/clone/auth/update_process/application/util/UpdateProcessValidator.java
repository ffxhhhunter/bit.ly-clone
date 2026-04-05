package ly.bit.clone.auth.update_process.application.util;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.application.exception.EditRequestRejectedException;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.domain.repository.UpdateProcessRepository;
import lombok.RequiredArgsConstructor;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.CreateUpdateProcessRequest;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorCode;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UpdateProcessValidator {
    private final UpdateProcessRepository updateProcessRepository;

    public void verifyNotStarted(CreateUpdateProcessRequest createUpdateProcessRequest) {
        updateProcessRepository.findByUser_Id(createUpdateProcessRequest.userId())
                .ifPresent(updateProcess -> {
                    throw new EditRequestRejectedException(HttpStatus.CONFLICT,
                            new ErrorDto(
                                    updateProcess.getId(),
                                    updateProcess.getProcessTypeEntity().getValue(),
                                    updateProcess.getProcessStepEntity().getValue(),
                                    ErrorCode.ALREADY_STARTED,
                                    "Update process already started",
                                    null
                            ));
                });
    }

    public void verifyConsistency(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest) {
        ProcessStep processStep = updateProcess.getProcessStepEntity().getValue();
        if (!processStep.equals(editRequest.processStep())) {
            throw new EditRequestRejectedException(HttpStatus.CONFLICT,
                    new ErrorDto(
                            updateProcess.getId(),
                            updateProcess.getProcessTypeEntity().getValue(),
                            processStep,
                            ErrorCode.INCONSISTENT_REQUEST,
                            "Expected %s process step".formatted(processStep),
                            null
                    ));
        }
    }
}
