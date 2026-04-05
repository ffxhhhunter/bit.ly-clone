package ly.bit.clone.auth.update_process.application.query_handler;

import ly.bit.clone.auth.update_process.domain.entity.ProcessType;
import ly.bit.clone.auth.update_process.domain.entity.ProcessTypeEntity;
import ly.bit.clone.auth.update_process.application.exception.ProcessTypeEntityNotFoundException;
import ly.bit.clone.auth.update_process.domain.repository.ProcessTypeEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetProcessTypeEntityQueryHandler {
    private final ProcessTypeEntityRepository processTypeEntityRepository;

    public ProcessTypeEntity getByValue(ProcessType processType) {
        return processTypeEntityRepository.findByValue(processType)
                .orElseThrow(() -> new ProcessTypeEntityNotFoundException("Process type %s not found"
                        .formatted(processType)));
    }
}
