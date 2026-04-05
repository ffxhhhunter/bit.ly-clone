package ly.bit.clone.auth.update_process.domain.repository;

import ly.bit.clone.auth.update_process.domain.entity.ProcessType;
import ly.bit.clone.auth.update_process.domain.entity.ProcessTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProcessTypeEntityRepository extends JpaRepository<ProcessTypeEntity, UUID> {
    Optional<ProcessTypeEntity> findByValue(ProcessType value);
}
