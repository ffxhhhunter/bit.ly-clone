package ly.bit.clone.auth.core.application.query_handler;

import ly.bit.clone.auth.core.application.exception.UserRoleEntityNotFoundException;
import ly.bit.clone.auth.core.domain.entity.UserRole;
import ly.bit.clone.auth.core.domain.entity.UserRoleEntity;
import ly.bit.clone.auth.core.domain.repository.UserRoleEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class GetUserRoleEntityQueryHandler {
    private final UserRoleEntityRepository userRoleEntityRepository;

    @Transactional
    public UserRoleEntity handle(UserRole value) {
        return userRoleEntityRepository.findByValue(value)
                .orElseThrow(() -> new UserRoleEntityNotFoundException("ser role %s not found".formatted(value)));
    }
}
