package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.*;

@SpringBootTest
@AutoConfigureMockMvc
public class RestUserControllerIT extends IntegrationTestBase {
    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        userDeletionRepository.deleteAll();
        userRepository.deleteAll();
        userStatusEntityRepository.deleteAll();
    }

    @Test
    void getById_shouldReturn200StatusWithResponse() throws Exception {
        User user = createUser();

        mockMvc.perform(get("/api/v1/users/%s".formatted(user.getId()))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(user.getId().toString()))
                .andExpect(jsonPath("$.is_premium").value(user.isPremium()))
                .andExpect(jsonPath("$.status").value(user.getUserStatusEntity().getValue().toString()));
    }

    @Test
    void getById_shouldReturn400Status_onMissingUser() throws Exception {
        mockMvc.perform(get("/api/v1/users/%s".formatted(USER_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
