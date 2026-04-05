package ly.bit.clone.user.service;

import ly.bit.clone.user.config.UserServiceProperties;
import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.exception.ScheduledUserDeletionNotFoundException;
import ly.bit.clone.user.exception.UserNotFoundException;
import ly.bit.clone.user.repository.ScheduledUserDeletionRepository;
import ly.bit.clone.user.web.dto.ScheduleUserDeletionRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static util.TestResources.*;

@ExtendWith(MockitoExtension.class)
public class ScheduledUserDeletionServiceTest {
    @Mock
    private ScheduledUserDeletionRepository userDeletionRepository;

    @Mock
    private UserService userService;

    @Mock
    private UserServiceProperties userServiceProperties;

    @InjectMocks
    private ScheduledUserDeletionService userDeletionService;

    @Test
    void create_shouldSave() {
        ScheduleUserDeletionRequest deletionRequest = buildScheduleUserDeletionRequest();
        User userToDelete = buildUpdatedUser(USER_IS_PREMIUM_STOCK, UserStatus.TO_DELETE);
        ScheduledUserDeletion expectedDeletion = buildScheduledUserDeletion();

        when(userService.updateById(USER_ID, UserStatus.TO_DELETE))
                .thenReturn(userToDelete);
        when(userDeletionRepository.saveAndFlush(any(ScheduledUserDeletion.class)))
                .thenReturn(expectedDeletion);

        ScheduledUserDeletion resultedDeletion = userDeletionService.create(deletionRequest);

        assertEquals(expectedDeletion, resultedDeletion);
    }

    @Test
    void create_shouldThrow_onMissingUser() {
        ScheduleUserDeletionRequest deletionRequest = buildScheduleUserDeletionRequest();

        when(userService.updateById(USER_ID, UserStatus.TO_DELETE))
                .thenThrow(UserNotFoundException.class);

        assertThrows(UserNotFoundException.class,
                () -> userDeletionService.create(deletionRequest));
    }

    @Test
    void getById_shouldReturnDeletion() {
        ScheduledUserDeletion expectedDeletion = buildScheduledUserDeletion();

        when(userDeletionRepository.findById(USER_DELETION_ID))
                .thenReturn(Optional.of(expectedDeletion));

        ScheduledUserDeletion resultedDeletion = userDeletionService.getById(USER_DELETION_ID);

        assertEquals(expectedDeletion, resultedDeletion);
    }

    @Test
    void getById_shouldThrow_onMissingDeletion() {
        when(userDeletionRepository.findById(USER_DELETION_ID))
                .thenReturn(Optional.empty());

        ScheduledUserDeletionNotFoundException exception = assertThrows(
                ScheduledUserDeletionNotFoundException.class,
                () -> userDeletionService.getById(USER_DELETION_ID)
        );

        assertEquals("Scheduled user deletion not found", exception.getMessage());
    }

    @Test
    void deleteById_shouldDelete() {
        userDeletionService.deleteById(USER_DELETION_ID);

        verify(userDeletionRepository).deleteById(USER_DELETION_ID);
    }
}
