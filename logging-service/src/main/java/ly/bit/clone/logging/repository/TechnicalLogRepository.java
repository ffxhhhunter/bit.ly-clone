package ly.bit.clone.logging.repository;

import ly.bit.clone.logging.entity.TechnicalLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TechnicalLogRepository extends JpaRepository<TechnicalLog, Long>,
        JpaSpecificationExecutor<TechnicalLog> {
}
