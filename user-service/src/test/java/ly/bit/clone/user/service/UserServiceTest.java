package ly.bit.clone.user.service;

import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import ly.bit.clone.user.exception.UserNotFoundException;
import ly.bit.clone.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static util.TestResources.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private UserStatusEntityService userStatusEntityService;

    @InjectMocks
    private UserService userService;

    @Test
    void create_shouldSave() {
        UserStatus userStatus = UserStatus.ACTIVE;
        UserStatusEntity userStatusEntity = buildUserStatusEntity(userStatus);
        User expectedUser = buildStockUser();

        when(userStatusEntityService.getByValue(userStatus))
                .thenReturn(userStatusEntity);
        when(userRepository.saveAndFlush(any(User.class)))
                .thenReturn(expectedUser);

        User resultedUser = userService.create();

        assertEquals(expectedUser, resultedUser);
    }

    @Test
    void getById_shouldReturnUser() {
        User expectedUser = buildStockUser();

        when(userRepository.findById(USER_ID))
                .thenReturn(Optional.of(expectedUser));

        User resultedUser = userService.getById(USER_ID);

        assertEquals(expectedUser, resultedUser);
    }

    @Test
    void getById_shouldThrow_onMissingUser() {
        when(userRepository.findById(USER_ID))
                .thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.getById(USER_ID)
        );

        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void updateById_shouldSave() {
        UserStatus userStatus = UserStatus.TO_DELETE;
        User stockUser = buildStockUser();
        User expectedUser = buildUpdatedUser(USER_IS_PREMIUM_UPDATED, userStatus);

        when(userRepository.findById(USER_ID))
                .thenReturn(Optional.of(stockUser));
        when(userRepository.saveAndFlush(stockUser))
                .thenReturn(expectedUser);

        User resultedUser = userService.updateById(USER_ID, userStatus);

        assertEquals(expectedUser, resultedUser);
    }

    @Test
    void updateById_shouldThrow_onMissingUser() {
        UserStatus userStatus = UserStatus.TO_DELETE;

        when(userRepository.findById(USER_ID))
                .thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(
                UserNotFoundException.class,
                () -> userService.updateById(USER_ID, userStatus)
        );

        assertEquals("User not found", exception.getMessage());
    }
}
