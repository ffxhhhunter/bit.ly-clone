package ly.bit.clone.auth.update_process.application.query_handler;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStepEntity;
import ly.bit.clone.auth.update_process.application.exception.ProcessStepEntityNotFoundException;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import ly.bit.clone.auth.update_process.domain.repository.ProcessStepEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetProcessStepEntityQueryHandler {
    private final ProcessStepEntityRepository processStepEntityRepository;

    public ProcessStepEntity getByValue(ProcessStep processStep) {
        return processStepEntityRepository.findByValue(processStep)
                .orElseThrow(() -> new ProcessStepEntityNotFoundException("Process step %s not found"
                        .formatted(processStep)));
    }
}
