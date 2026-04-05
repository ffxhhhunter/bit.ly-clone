package ly.bit.clone.auth.update_process.application.use_case;

import ly.bit.clone.auth.core.infrastructure.config.AuthServiceProperties;
import ly.bit.clone.auth.update_process.application.query_handler.GetUpdateProcessByIdQueryHandler;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.application.util.UpdateProcessValidator;
import ly.bit.clone.auth.update_process.application.util.UpdateProcessScheduleService;
import ly.bit.clone.auth.update_process.application.factory.UpdateProcessHandlerFactory;
import ly.bit.clone.auth.update_process.application.factory.UpdateProcessHookFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@Component
@RequiredArgsConstructor
public class EditUpdateProcessUseCase {
    private final UpdateProcessValidator updateProcessValidator;
    private final UpdateProcessScheduleService updateProcessScheduleService;
    private final UpdateProcessHandlerFactory updateProcessHandlerFactory;
    private final UpdateProcessHookFactory updateProcessHookFactory;
    private final GetUpdateProcessByIdQueryHandler getUpdateProcessByIdQueryHandler;

    @Transactional
    public UpdateProcess execute(UUID processId, EditUpdateProcessRequest editRequest) {
        UpdateProcess updateProcess = getUpdateProcessByIdQueryHandler.handle(processId);
        updateProcessValidator.verifyConsistency(updateProcess, editRequest);

        AuthServiceProperties.Transition updateTransition = updateProcessScheduleService.getUpdateTransition(
                updateProcess.getProcessTypeEntity().getValue(),
                updateProcess.getProcessStepEntity().getValue()
        );

        return passUpdateTransition(updateTransition, updateProcess, editRequest);
    }

    private UpdateProcess passUpdateTransition(AuthServiceProperties.Transition transition,
                                               UpdateProcess updateProcess,
                                               EditUpdateProcessRequest editRequest) {
        AtomicReference<UpdateProcess> atomicUpdateProcess = new AtomicReference<>(updateProcess);

        atomicUpdateProcess.getAndUpdate(process ->
                updateProcessHandlerFactory.getHandler(transition.getStep()).handle(process, editRequest));
        atomicUpdateProcess.getAndUpdate(process ->
                updateProcessHookFactory.getPrimaryHook().handle(process, editRequest));

        if (transition.getHooks() != null) {
            transition.getHooks().forEach(hook ->
                    atomicUpdateProcess.getAndUpdate(process ->
                            updateProcessHookFactory.getHook(hook).handle(process, editRequest)));
        }

        return atomicUpdateProcess.get();
    }
}
