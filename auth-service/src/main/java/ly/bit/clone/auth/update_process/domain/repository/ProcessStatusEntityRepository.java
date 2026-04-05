package ly.bit.clone.auth.update_process.domain.repository;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStatus;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProcessStatusEntityRepository extends JpaRepository<ProcessStatusEntity, UUID> {
    Optional<ProcessStatusEntity> findByValue(ProcessStatus value);
}
