package ly.bit.clone.link.external.client;

import ly.bit.clone.link.external.dto.UserDto;

import java.util.UUID;

public interface ExternalUserServiceClient {
    UserDto getUserById(UUID userId);
}
