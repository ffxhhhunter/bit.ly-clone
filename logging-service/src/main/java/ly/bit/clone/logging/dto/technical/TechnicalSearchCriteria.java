package ly.bit.clone.logging.dto.technical;

import ly.bit.clone.logging.dto.LogLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Builder
public class TechnicalSearchCriteria {
    private List<LogLevel> levels;
    private List<String> serviceNames;
    private String correlationId;
    private Instant fromDate;
    private Instant toDate;
}
