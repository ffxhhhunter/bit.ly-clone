package ly.bit.clone.auth.core.domain.repository;

import ly.bit.clone.auth.core.domain.entity.UserCredentials;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserCredentialsRepository extends JpaRepository<UserCredentials, UUID> {
    Optional<UserCredentials> findByUserId(UUID userId);
    Optional<UserCredentials> findByUsername(String username);
    void deleteByUserId(UUID userId);
}
