package ly.bit.clone.auth.core.domain.repository;

import ly.bit.clone.auth.core.domain.entity.UserRole;
import ly.bit.clone.auth.core.domain.entity.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRoleEntityRepository extends JpaRepository<UserRoleEntity, Long> {
    Optional<UserRoleEntity> findByValue(UserRole value);
}
