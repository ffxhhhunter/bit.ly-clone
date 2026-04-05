package ly.bit.clone.statistics.infrastructure.web.dto.link;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record TimestampVisitEntry(
        @JsonProperty("timestamp")
        @JsonFormat(shape = JsonFormat.Shape.STRING,
                    pattern = "yyy-MM-dd HH:mm:ss",
                    timezone = "UTC")
        Instant timestamp,

        @JsonProperty("visits_count")
        Integer visits_count) {
}
