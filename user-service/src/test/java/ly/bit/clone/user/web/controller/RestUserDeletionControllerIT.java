package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.entity.UserStatus;
import ly.bit.clone.user.web.dto.ScheduleUserDeletionRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.*;

@SpringBootTest
@AutoConfigureMockMvc
public class RestUserDeletionControllerIT extends IntegrationTestBase {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @TestConfiguration
    static class TestConfig {
        @Bean
        ObjectMapper objectMapper() {
            return new ObjectMapper();
        }
    }

    @BeforeEach
    void setUp() {
        userDeletionRepository.deleteAll();
        userRepository.deleteAll();
        userStatusEntityRepository.deleteAll();
    }

    @Test
    void create_shouldReturn201StatusWithResponse() throws Exception {
        User user = createUser();
        createStatus(UserStatus.TO_DELETE);
        ScheduleUserDeletionRequest scheduleRequest = new ScheduleUserDeletionRequest(user.getId());
        String scheduleRequestJson = objectMapper.writeValueAsString(scheduleRequest);

        mockMvc.perform(post("/api/v1/scheduled-user-deletions")
                .contentType(MediaType.APPLICATION_JSON)
                        .content(scheduleRequestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.user_id").value(user.getId().toString()));
    }

    @Test
    void create_shouldReturn400Status_onValidationError() throws Exception {
        ScheduleUserDeletionRequest invalidScheduleRequest = new ScheduleUserDeletionRequest(null);
        String scheduleRequestJson = objectMapper.writeValueAsString(invalidScheduleRequest);

        mockMvc.perform(post("/api/v1/scheduled-user-deletions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(scheduleRequestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getById_shouldReturn200StatusWithDeletion() throws Exception {
        ScheduledUserDeletion userDeletion = createDeletion();

        mockMvc.perform(get("/api/v1/scheduled-user-deletions/%s".formatted(userDeletion.getId()))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user_id").value(userDeletion.getUser().getId().toString()));
    }

    @Test
    void getById_shouldReturn400Status_onMissingDeletion() throws Exception {
        mockMvc.perform(get("/api/v1/scheduled-user-deletions/%s".formatted(USER_DELETION_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteById_shouldReturn200Status() throws Exception {
        mockMvc.perform(delete("/api/v1/scheduled-user-deletions/%s".formatted(USER_DELETION_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}
