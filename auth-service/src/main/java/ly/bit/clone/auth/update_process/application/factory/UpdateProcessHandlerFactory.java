package ly.bit.clone.auth.update_process.application.factory;

import ly.bit.clone.auth.core.application.exception.NotImplementedException;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.application.use_case.handler.UpdateProcessHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UpdateProcessHandlerFactory {
    private final Map<ProcessStep, UpdateProcessHandler> updateHandlerMap;

    public UpdateProcessHandlerFactory(List<UpdateProcessHandler> updateProcessHandlers) {
        this.updateHandlerMap = updateProcessHandlers.stream().collect(Collectors.toMap(
                UpdateProcessHandler::getType,
                updateProcessHandler -> updateProcessHandler
        ));
    }

    public UpdateProcessHandler getHandler(ProcessStep updateStep) {
        return Optional.ofNullable(updateHandlerMap.get(updateStep))
                .orElseThrow(() -> new NotImplementedException("Unknown handler type: %s"
                        .formatted(updateStep)));
    }
}
