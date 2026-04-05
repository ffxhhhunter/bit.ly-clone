package ly.bit.clone.statistics.infrastructure.web.dto.link;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.List;

public record LinkStatisticsResponse(@JsonProperty("overall_clicks_count") Integer overallClicksCount,
                                     @JsonProperty("unique_clicks_count") Integer uniqueClicksCount,
                                     @JsonProperty("last_click_timestamp") Instant lastClickTimestamp,
                                     @JsonProperty("timestamp_visit_graph") List<TimestampVisitEntry> timestampVisitEntryGraph,
                                     @JsonProperty("country_visit_graph") List<CountryVisitEntry> countryVisitEntryGraph) {
}
