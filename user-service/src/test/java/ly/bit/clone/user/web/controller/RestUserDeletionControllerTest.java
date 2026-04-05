package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.exception.ScheduledUserDeletionNotFoundException;
import ly.bit.clone.user.service.ScheduledUserDeletionService;
import ly.bit.clone.user.web.dto.ScheduleUserDeletionRequest;
import ly.bit.clone.user.web.dto.ScheduledUserDeletionDto;
import ly.bit.clone.user.web.mapper.ScheduledUserDeletionMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.*;

@WebMvcTest(RestUserDeletionController.class)
@AutoConfigureMockMvc
public class RestUserDeletionControllerTest {
    @MockitoBean
    private ScheduledUserDeletionService userDeletionService;

    @MockitoBean
    private ScheduledUserDeletionMapper userDeletionMapper;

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

    @Test
    void create_shouldReturn201StatusWithResponse() throws Exception {
        ScheduleUserDeletionRequest scheduleRequest = buildScheduleUserDeletionRequest();
        ScheduledUserDeletionDto expectedDto = buildScheduledUserDeletionDto();
        ScheduledUserDeletion userDeletion = buildScheduledUserDeletion();
        String scheduleRequestJson = objectMapper.writeValueAsString(scheduleRequest);

        when(userDeletionService.create(any(ScheduleUserDeletionRequest.class)))
                .thenReturn(userDeletion);
        when(userDeletionMapper.toDto(userDeletion))
                .thenReturn(expectedDto);

        mockMvc.perform(post("/api/v1/scheduled-user-deletions")
                .contentType(MediaType.APPLICATION_JSON)
                        .content(scheduleRequestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.user_id").value(expectedDto.userId().toString()))
                .andExpect(jsonPath("$.delete_date").value(expectedDto.deleteDate().toString()));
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
        ScheduledUserDeletion userDeletion = buildScheduledUserDeletion();
        ScheduledUserDeletionDto expectedDto = buildScheduledUserDeletionDto();

        when(userDeletionService.getById(USER_DELETION_ID))
                .thenReturn(userDeletion);
        when(userDeletionMapper.toDto(userDeletion))
                .thenReturn(expectedDto);

        mockMvc.perform(get("/api/v1/scheduled-user-deletions/%s".formatted(USER_DELETION_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user_id").value(expectedDto.userId().toString()))
                .andExpect(jsonPath("$.delete_date").value(expectedDto.deleteDate().toString()));
    }

    @Test
    void getById_shouldReturn400Status_onMissingDeletion() throws Exception {
        when(userDeletionService.getById(USER_DELETION_ID))
                .thenThrow(ScheduledUserDeletionNotFoundException.class);

        mockMvc.perform(get("/api/v1/scheduled-user-deletions/%s".formatted(USER_DELETION_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteById_shouldReturn200Status() throws Exception {
        mockMvc.perform(delete("/api/v1/scheduled-user-deletions/%s".formatted(USER_DELETION_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(userDeletionService).deleteById(USER_DELETION_ID);
    }
}
