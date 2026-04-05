package ly.bit.clone.auth.update_process.application.use_case.handler;

import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;

public abstract class UpdateProcessHandler {
    public abstract ProcessStep getType();
    public abstract UpdateProcess handle(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest);
}
