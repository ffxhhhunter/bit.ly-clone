package ly.bit.clone.auth.update_process.application.query_handler;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStatus;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStatusEntity;
import ly.bit.clone.auth.update_process.application.exception.ProcessStatusEntityNotFoundException;
import ly.bit.clone.auth.update_process.domain.repository.ProcessStatusEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class GetProcessStatusEntityQueryHandler {
    private final ProcessStatusEntityRepository processStatusEntityRepository;

    public ProcessStatusEntity getByValue(ProcessStatus processStatus) {
        return processStatusEntityRepository.findByValue(processStatus)
                .orElseThrow(() -> new ProcessStatusEntityNotFoundException("Process status %s not found"
                        .formatted(processStatus)));
    }
}
