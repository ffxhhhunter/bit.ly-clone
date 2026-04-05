package ly.bit.clone.user.external;

import java.util.UUID;

public interface ExternalAuthServiceClient {
    void deleteUserCredentialsByUserId(UUID userId);
    void deleteUpdateProcessesByUserId(UUID userId);
}
