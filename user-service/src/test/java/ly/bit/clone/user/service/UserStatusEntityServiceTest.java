package ly.bit.clone.user.service;

import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import ly.bit.clone.user.exception.UserStatusEntityNotFoundException;
import ly.bit.clone.user.repository.UserStatusEntityRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static util.TestResources.*;

@ExtendWith(MockitoExtension.class)
public class UserStatusEntityServiceTest {
    @Mock
    private UserStatusEntityRepository userStatusEntityRepository;

    @InjectMocks
    private UserStatusEntityService userStatusEntityService;

    @Test
    void getByValue_shouldReturnEntity() {
        UserStatus userStatus = UserStatus.ACTIVE;
        UserStatusEntity expectedEntity = buildUserStatusEntity(userStatus);

        when(userStatusEntityRepository.findByValue(userStatus))
                .thenReturn(Optional.of(expectedEntity));

        UserStatusEntity resultedEntity = userStatusEntityService.getByValue(userStatus);

        assertEquals(expectedEntity, resultedEntity);
    }

    @Test
    void getByValue_shouldThrow_onMissingEntity() {
        UserStatus userStatus = UserStatus.ACTIVE;

        when(userStatusEntityRepository.findByValue(userStatus))
                .thenReturn(Optional.empty());

        UserStatusEntityNotFoundException exception = assertThrows(
                UserStatusEntityNotFoundException.class,
                () -> userStatusEntityService.getByValue(userStatus)
        );

        assertEquals("User status %s not found".formatted(userStatus), exception.getMessage());
    }
}
