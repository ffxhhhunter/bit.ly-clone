package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.entity.UserStatusEntity;
import ly.bit.clone.user.repository.ScheduledUserDeletionRepository;
import ly.bit.clone.user.repository.UserRepository;
import ly.bit.clone.user.repository.UserStatusEntityRepository;
import ly.bit.clone.user.service.UserStatusEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Instant;
import java.util.TimeZone;

@Testcontainers
public abstract class IntegrationTestBase {
    @Autowired
    protected ScheduledUserDeletionRepository userDeletionRepository;

    @Autowired
    protected UserRepository userRepository;

    @Autowired
    protected UserStatusEntityRepository userStatusEntityRepository;

    static {
        TimeZone.setDefault(TimeZone.getTimeZone("Europe/Kyiv"));
    }

    @Container
    static PostgreSQLContainer<?> container = new PostgreSQLContainer<>("postgres:14")
            .withDatabaseName("user_service")
            .withUsername("root")
            .withPassword("root");

    @DynamicPropertySource
    static void setContainer(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", container::getJdbcUrl);
        registry.add("spring.datasource.username", container::getUsername);
        registry.add("spring.datasource.password", container::getPassword);
    }

    protected UserStatusEntity createStatus(UserStatus userStatus) {
        return userStatusEntityRepository.findByValue(userStatus)
                .orElseGet(() -> userStatusEntityRepository.saveAndFlush(UserStatusEntity.builder()
                        .value(userStatus)
                        .build()));
    }

    protected User createUser() {
        return userRepository.save(User.createUser(createStatus(UserStatus.ACTIVE)));
    }

    protected ScheduledUserDeletion createDeletion() {
        return userDeletionRepository.save(ScheduledUserDeletion.builder()
                .user(createUser())
                .deleteDate(Instant.now())
                .build());
    }
}
