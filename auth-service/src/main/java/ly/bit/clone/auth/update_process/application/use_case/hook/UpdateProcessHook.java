package ly.bit.clone.auth.update_process.application.use_case.hook;

import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;

public abstract class UpdateProcessHook {
    public abstract UpdateHookType getType();
    public abstract UpdateProcess handle(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest);
}
