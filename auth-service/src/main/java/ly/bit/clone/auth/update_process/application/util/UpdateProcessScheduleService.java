package ly.bit.clone.auth.update_process.application.util;

import ly.bit.clone.auth.core.infrastructure.config.AuthServiceProperties;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.domain.entity.ProcessType;
import ly.bit.clone.auth.core.application.exception.NotImplementedException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UpdateProcessScheduleService {
    private final AuthServiceProperties authServiceProperties;

    public AuthServiceProperties.Transition getUpdateTransition(ProcessType processType, ProcessStep processStep) {
        return getScheduleByProcessType(processType).stream()
                .filter(transition -> transition.getStep().equals(processStep))
                .findFirst()
                .orElseThrow(() -> new NotImplementedException("Cannot find any update transition"));
    }

    public ProcessStep getNextProcessStep(ProcessType processType, ProcessStep processStep) {
        List<AuthServiceProperties.Transition> schedule = getScheduleByProcessType(processType);

        for (int i = 0; i < schedule.size(); i++) {
            if (schedule.get(i).getStep().equals(processStep) && i + 1 < schedule.size()) {
                return schedule.get(i + 1).getStep();
            }
        }

        return processStep;
    }

    private List<AuthServiceProperties.Transition> getScheduleByProcessType(ProcessType updateType) {
        AuthServiceProperties.Schedule schedule = authServiceProperties.getUpdateCredentials().getSchedule();
        return switch (updateType) {
            case UPDATE_EMAIL -> schedule.getUpdateEmail();
            case UPDATE_PASSWORD -> schedule.getUpdatePassword();
        };
    }
}
