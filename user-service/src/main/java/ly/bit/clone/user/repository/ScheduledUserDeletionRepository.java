package ly.bit.clone.user.repository;

import ly.bit.clone.user.entity.ScheduledUserDeletion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface ScheduledUserDeletionRepository extends JpaRepository<ScheduledUserDeletion, UUID> {
    List<ScheduledUserDeletion> findAllByDeleteDateLessThan(Instant instant);
    void deleteByUser_Id(UUID userId);
}
