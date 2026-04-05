package ly.bit.clone.statistics.infrastructure.web.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UserStatisticsResponse(@JsonProperty("link_conversion") LinkConversionResponse linkConversionResponse,
                                     @JsonProperty("overall_clicks_count") Long overallClicksCount,
                                     @JsonProperty("average_clicks_per_link") Long averageLinkClicks) {
}
