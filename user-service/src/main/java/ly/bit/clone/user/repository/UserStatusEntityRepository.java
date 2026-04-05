package ly.bit.clone.user.repository;

import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserStatusEntityRepository extends JpaRepository<UserStatusEntity, UUID> {
    Optional<UserStatusEntity> findByValue(UserStatus value);
}
