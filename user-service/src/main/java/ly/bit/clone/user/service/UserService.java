package ly.bit.clone.user.service;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import ly.bit.clone.user.exception.UserNotFoundException;
import ly.bit.clone.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserStatusEntityService userStatusEntityService;

    @Transactional
    public User create() {
        UserStatusEntity userStatusEntity = userStatusEntityService.getByValue(UserStatus.ACTIVE);
        User user = User.createUser(userStatusEntity);
        return userRepository.saveAndFlush(user);
    }

    @Transactional
    public User getById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
    }

    @Transactional
    public User updateById(UUID userId, UserStatus userStatus) {
        User user = getById(userId);
        UserStatusEntity newStatusEntity = userStatusEntityService.getByValue(userStatus);
        user.setUserStatusEntity(newStatusEntity);
        return userRepository.saveAndFlush(user);
    }
}
