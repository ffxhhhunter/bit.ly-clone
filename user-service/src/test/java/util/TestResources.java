package util;

import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import ly.bit.clone.user.web.dto.ScheduleUserDeletionRequest;
import ly.bit.clone.user.web.dto.ScheduledUserDeletionDto;
import ly.bit.clone.user.web.dto.UserResponse;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

public class TestResources {
    public static final UUID USER_ID = UUID.randomUUID();
    public static final UUID USER_DELETION_ID = UUID.randomUUID();

    public static final boolean USER_IS_PREMIUM_STOCK = false;
    public static final boolean USER_IS_PREMIUM_UPDATED = false;

    public static final Instant USER_CREATED_AT = Instant.now();
    public static final Instant USER_DELETE_DATE = Instant.now().plus(Duration.ofHours(1));

    public static UserStatusEntity buildUserStatusEntity(UserStatus userStatus) {
        return UserStatusEntity.builder()
                .value(userStatus)
                .build();
    }

    public static User buildStockUser() {
        return User.builder()
                .id(USER_ID)
                .isPremium(USER_IS_PREMIUM_STOCK)
                .userStatusEntity(buildUserStatusEntity(UserStatus.ACTIVE))
                .createdAt(USER_CREATED_AT)
                .build();
    }

    public static User buildUpdatedUser(boolean isPremium, UserStatus userStatus) {
        return User.builder()
                .id(USER_ID)
                .isPremium(isPremium)
                .userStatusEntity(buildUserStatusEntity(userStatus))
                .createdAt(USER_CREATED_AT)
                .build();
    }

    public static ScheduledUserDeletion buildScheduledUserDeletion() {
        return ScheduledUserDeletion.builder()
                .id(USER_DELETION_ID)
                .user(buildStockUser())
                .deleteDate(USER_DELETE_DATE)
                .build();
    }

    public static ScheduleUserDeletionRequest buildScheduleUserDeletionRequest() {
        return new ScheduleUserDeletionRequest(USER_ID);
    }

    public static ScheduledUserDeletionDto buildScheduledUserDeletionDto() {
        return new ScheduledUserDeletionDto(USER_ID, USER_DELETE_DATE);
    }

    public static UserResponse buildUserResponse() {
        return new UserResponse(
                USER_ID,
                USER_IS_PREMIUM_STOCK,
                UserStatus.ACTIVE,
                USER_CREATED_AT
        );
    }
}
