package ly.bit.clone.auth.update_process.domain.repository;

import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UpdateProcessRepository extends JpaRepository<UpdateProcess, UUID> {
    Optional<UpdateProcess> findByUser_Id(UUID userId);
    List<UpdateProcess> findAllByExpiresAtLessThan(Instant instant);
    boolean existsByUserId(UUID userId);
    void deleteByUserId(UUID userId);
}
