package ly.bit.clone.statistics.infrastructure.web.dto.link;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CountryVisitEntry(@JsonProperty("country_name") String countryName,
                                @JsonProperty("visits_count") Integer visits_count) {
}
