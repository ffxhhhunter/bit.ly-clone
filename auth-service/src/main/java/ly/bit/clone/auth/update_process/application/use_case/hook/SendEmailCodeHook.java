package ly.bit.clone.auth.update_process.application.use_case.hook;

import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.core.application.util.EmailCodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class SendEmailCodeHook extends UpdateProcessHook {
    private final EmailCodeGenerator emailCodeGenerator;

    @Override
    public UpdateHookType getType() {
        return UpdateHookType.SEND_EMAIL_CODE;
    }

    @Override
    @Transactional
    public UpdateProcess handle(UpdateProcess updateProcess, EditUpdateProcessRequest editRequest) {
        updateProcess.setSentEmailCode(emailCodeGenerator.generateEmailCode());
        return updateProcess;
    }
}
