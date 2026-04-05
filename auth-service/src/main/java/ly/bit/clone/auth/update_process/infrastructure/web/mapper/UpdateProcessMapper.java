package ly.bit.clone.auth.update_process.infrastructure.web.mapper;

import ly.bit.clone.auth.update_process.infrastructure.web.dto.UpdateProcessDto;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import org.springframework.stereotype.Component;

@Component
public class UpdateProcessMapper {
    public UpdateProcessDto toDto(UpdateProcess updateProcess) {
        return new UpdateProcessDto(
                updateProcess.getId(),
                updateProcess.getProcessStatusEntity().getValue(),
                updateProcess.getProcessTypeEntity().getValue(),
                updateProcess.getProcessStepEntity().getValue()
        );
    }
}
