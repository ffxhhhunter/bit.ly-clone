package ly.bit.clone.link.external.dto;

import java.time.Instant;
import java.util.UUID;

public record UserDto(UUID id,
                      boolean isPremium,
                      UserStatus status,
                      Instant createdAt) {
}
