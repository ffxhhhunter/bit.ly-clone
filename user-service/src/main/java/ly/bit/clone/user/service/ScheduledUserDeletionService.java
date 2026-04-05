package ly.bit.clone.user.service;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.user.config.UserServiceProperties;
import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.exception.ScheduledUserDeletionNotFoundException;
import ly.bit.clone.user.repository.ScheduledUserDeletionRepository;
import ly.bit.clone.user.web.dto.ScheduleUserDeletionRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScheduledUserDeletionService {
    private final ScheduledUserDeletionRepository userDeletionRepository;
    private final UserService userService;
    private final UserServiceProperties userServiceProperties;

    @Transactional
    public ScheduledUserDeletion create(ScheduleUserDeletionRequest deletionRequest) {
        User userToDelete = userService.updateById(deletionRequest.userId(), UserStatus.TO_DELETE);
        Instant deleteDate = Instant.now().plus(userServiceProperties.getUserDeletionSchedule());
        ScheduledUserDeletion scheduledUserDeletion = ScheduledUserDeletion.of(userToDelete, deleteDate);
        return userDeletionRepository.saveAndFlush(scheduledUserDeletion);
    }

    @Transactional
    public ScheduledUserDeletion getById(UUID deletionId) {
        return userDeletionRepository.findById(deletionId)
                .orElseThrow(ScheduledUserDeletionNotFoundException::new);
    }

    @Transactional
    public void deleteById(UUID deletionId) {
        userDeletionRepository.deleteById(deletionId);
    }
}
