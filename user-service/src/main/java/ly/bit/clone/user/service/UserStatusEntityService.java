package ly.bit.clone.user.service;

import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import ly.bit.clone.user.exception.UserStatusEntityNotFoundException;
import ly.bit.clone.user.repository.UserStatusEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class UserStatusEntityService {
    private final UserStatusEntityRepository userStatusEntityRepository;

    @Transactional
    public UserStatusEntity getByValue(UserStatus value) {
        return userStatusEntityRepository.findByValue(value)
                .orElseThrow(() -> new UserStatusEntityNotFoundException("User status %s not found"
                        .formatted(value)));
    }
}
