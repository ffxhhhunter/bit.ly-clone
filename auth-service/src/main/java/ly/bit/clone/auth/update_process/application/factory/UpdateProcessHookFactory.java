package ly.bit.clone.auth.update_process.application.factory;

import ly.bit.clone.auth.core.application.exception.NotImplementedException;
import ly.bit.clone.auth.update_process.application.use_case.hook.UpdateHookType;
import ly.bit.clone.auth.update_process.application.use_case.hook.UpdateProcessHook;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UpdateProcessHookFactory {
    private final Map<UpdateHookType, UpdateProcessHook> updateHookMap;

    public UpdateProcessHookFactory(List<UpdateProcessHook> updateProcessHooks) {
        this.updateHookMap = updateProcessHooks.stream().collect(Collectors.toMap(
                UpdateProcessHook::getType,
                updateProcessHook -> updateProcessHook
        ));
    }

    public UpdateProcessHook getPrimaryHook() {
        return getHook(UpdateHookType.SWITCH_STEP);
    }

    public UpdateProcessHook getHook(UpdateHookType updateHookType) {
        return Optional.ofNullable(updateHookMap.get(updateHookType))
                .orElseThrow(() -> new NotImplementedException("Unknown hook type: %s"
                        .formatted(updateHookType)));
    }
}
