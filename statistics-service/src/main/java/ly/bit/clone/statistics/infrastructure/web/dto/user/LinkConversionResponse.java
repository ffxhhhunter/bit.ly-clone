package ly.bit.clone.statistics.infrastructure.web.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LinkConversionResponse(@JsonProperty("created_links_count") Long createdLinksCount,
                                     @JsonProperty("clicked_links_count") Long clickedLinksCount) {
}
