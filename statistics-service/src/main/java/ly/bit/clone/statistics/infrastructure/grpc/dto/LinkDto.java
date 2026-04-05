package ly.bit.clone.statistics.infrastructure.grpc.dto;

import java.time.Instant;
import java.util.UUID;

public record LinkDto(UUID id,
                      String originalLink,
                      String shortedLink,
                      Instant createdAt) {
}
