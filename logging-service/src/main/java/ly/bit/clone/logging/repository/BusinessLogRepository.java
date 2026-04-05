package ly.bit.clone.logging.repository;

import ly.bit.clone.logging.entity.BusinessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BusinessLogRepository extends JpaRepository<BusinessLog, Long>,
        JpaSpecificationExecutor<BusinessLog> {
}
