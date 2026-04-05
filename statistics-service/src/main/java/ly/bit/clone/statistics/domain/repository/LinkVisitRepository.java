package ly.bit.clone.statistics.domain.repository;

import ly.bit.clone.statistics.domain.entity.LinkVisit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LinkVisitRepository extends JpaRepository<LinkVisit, Long> {
    List<LinkVisit> findAllByLinkId(UUID linkId);
    long countByLinkId(UUID linkId);
    void deleteAllByLinkId(UUID linkId);
}
