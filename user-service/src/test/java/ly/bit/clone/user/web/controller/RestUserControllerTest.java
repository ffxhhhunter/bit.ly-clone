package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.exception.UserNotFoundException;
import ly.bit.clone.user.service.UserService;
import ly.bit.clone.user.web.dto.UserResponse;
import ly.bit.clone.user.web.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.*;

@WebMvcTest(RestUserController.class)
@AutoConfigureMockMvc
public class RestUserControllerTest {
    @MockitoBean
    private UserService userService;

    @MockitoBean
    private UserMapper userMapper;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getById_shouldReturn200StatusWithResponse() throws Exception {
        UserResponse expectedResponse = buildUserResponse();
        User user = buildStockUser();

        when(userService.getById(USER_ID))
                .thenReturn(user);
        when(userMapper.toResponse(user))
                .thenReturn(expectedResponse);

        mockMvc.perform(get("/api/v1/users/%s".formatted(USER_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(expectedResponse.id().toString()))
                .andExpect(jsonPath("$.is_premium").value(expectedResponse.isPremium()))
                .andExpect(jsonPath("$.status").value(expectedResponse.status().toString()))
                .andExpect(jsonPath("$.created_at").value(expectedResponse.createdAt().toString()));
    }

    @Test
    void getById_shouldReturn400Status_onMissingUser() throws Exception {
        when(userService.getById(USER_ID))
                .thenThrow(UserNotFoundException.class);

        mockMvc.perform(get("/api/v1/users/%s".formatted(USER_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}
