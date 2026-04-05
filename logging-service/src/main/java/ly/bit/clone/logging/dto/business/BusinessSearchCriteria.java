package ly.bit.clone.logging.dto.business;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Builder
public class BusinessSearchCriteria {
    private List<String> serviceNames;
    private List<Long> userIds;
    private String correlationId;
    private Instant fromDate;
    private Instant toDate;
}
