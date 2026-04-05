package ly.bit.clone.auth.core.infrastructure.grpc.dto;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id,
                           boolean isPremium,
                           UserStatus status,
                           Instant createdAt) {
}
