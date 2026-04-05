package ly.bit.clone.auth.update_process.domain.repository;

import ly.bit.clone.auth.update_process.domain.entity.ProcessStepEntity;
import ly.bit.clone.auth.update_process.domain.entity.ProcessStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProcessStepEntityRepository extends JpaRepository<ProcessStepEntity, UUID> {
    Optional<ProcessStepEntity> findByValue(ProcessStep value);
}
