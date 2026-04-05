package ly.bit.clone.auth.update_process.application.use_case.hook;

import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.application.util.UpdateProcessScheduleService;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.application.query_handler.GetProcessStepEntityQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class SwitchStepHook extends UpdateProcessHook {
    private final UpdateProcessScheduleService scheduleService;
    private final GetProcessStepEntityQueryHandler getProcessStepEntityQueryHandler;

    @Override
    public UpdateHookType getType() {
        return UpdateHookType.SWITCH_STEP;
    }

    @Override
    @Transactional
    public UpdateProcess handle(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest) {
        ProcessStep nextStep = scheduleService.getNextProcessStep(
                updateProcess.getProcessTypeEntity().getValue(),
                updateProcess.getProcessStepEntity().getValue()
        );
        updateProcess.setProcessStepEntity(getProcessStepEntityQueryHandler.getByValue(nextStep));
        return updateProcess;
    }
}
