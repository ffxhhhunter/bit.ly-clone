package ly.bit.clone.link.controller;

import ly.bit.clone.link.entity.Link;
import ly.bit.clone.link.exception.LinkNotFoundException;
import ly.bit.clone.link.exception.PremiumRequiredException;
import ly.bit.clone.link.service.LinkService;
import ly.bit.clone.link.web.controller.RestLinkController;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.LinkResponse;
import ly.bit.clone.link.web.dto.UpdateLinkRequest;
import ly.bit.clone.link.web.mapper.LinkMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static util.TestResources.*;

@WebMvcTest(RestLinkController.class)
@AutoConfigureMockMvc
public class RestLinkControllerTest {
    @MockitoBean
    private LinkService linkService;

    @MockitoBean
    private LinkMapper linkMapper;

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
        CreateLinkRequest createLinkRequest = buildCreateLinkRequest();
        Link link = buildStockLink();
        LinkResponse expectedResponse = buildStockLinkResponse();
        String createRequestJson = objectMapper.writeValueAsString(createLinkRequest);

        when(linkService.create(any(CreateLinkRequest.class)))
                .thenReturn(link);
        when(linkMapper.toResponse(link))
                .thenReturn(expectedResponse);

        mockMvc.perform(post("/api/v1/links")
                .contentType(MediaType.APPLICATION_JSON)
                .content(createRequestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(expectedResponse.id().toString()))
                .andExpect(jsonPath("$.owner_id").value(expectedResponse.ownerId().toString()))
                .andExpect(jsonPath("$.original_link").value(expectedResponse.originalLink()))
                .andExpect(jsonPath("$.shorted_link").value(expectedResponse.shortedLink()))
                .andExpect(jsonPath("$.created_at").value(expectedResponse.createdAt().toString()));
    }

    @ParameterizedTest
    @MethodSource("provideAllCreateRequestArguments")
    void create_shouldReturn400Status_onRequestValidationError(CreateLinkRequest createLinkRequest) throws Exception {
        String createRequestJson = objectMapper.writeValueAsString(createLinkRequest);

        mockMvc.perform(post("/api/v1/links")
                .contentType(MediaType.APPLICATION_JSON)
                .content(createRequestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void create_shouldReturn403Status_onPremiumRequired() throws Exception {
        CreateLinkRequest createLinkRequest = buildCreateLinkRequest();
        String createRequestJson = objectMapper.writeValueAsString(createLinkRequest);

        when(linkService.create(any(CreateLinkRequest.class)))
                .thenThrow(PremiumRequiredException.class);

        mockMvc.perform(post("/api/v1/links")
                .contentType(MediaType.APPLICATION_JSON)
                .content(createRequestJson))
                .andExpect(status().isForbidden());
    }

    @Test
    void getAllByOwnerId_shouldReturn200StatusWithResponseList() throws Exception {
        List<Link> linkList = List.of(buildStockLink());
        List<LinkResponse> expectedResponseList = List.of(buildStockLinkResponse());

        when(linkService.getAllByOwnerId(OWNER_ID))
                .thenReturn(linkList);
        when(linkMapper.toResponseList(linkList))
                .thenReturn(expectedResponseList);

        mockMvc.perform(get("/api/v1/links/%s".formatted(OWNER_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedResponseList.size())));
    }

    @Test
    void getALlByOwnerId_shouldReturn200StatusWithEmptyList_onMissingLinks() throws Exception {
        List<Link> linkList = List.of();
        List<LinkResponse> expectedResponseList = List.of();

        when(linkService.getAllByOwnerId(OWNER_ID))
                .thenReturn(linkList);
        when(linkMapper.toResponseList(linkList))
                .thenReturn(expectedResponseList);

        mockMvc.perform(get("/api/v1/links/%s".formatted(OWNER_ID))
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(expectedResponseList.size())));
    }

    @Test
    void updateById_shouldReturn200StatusWithUpdatedResponse() throws Exception {
        UpdateLinkRequest updateLinkRequest = buildUpdateLinkRequest();
        LinkResponse expectedResponse = buildUpdatedLinkResponse();
        Link updatedLink = buildUpdatedLink();
        String updateRequestJson = objectMapper.writeValueAsString(updateLinkRequest);

        when(linkService.updateById(any(UUID.class), any(UpdateLinkRequest.class)))
                .thenReturn(updatedLink);
        when(linkMapper.toResponse(updatedLink))
                .thenReturn(expectedResponse);

        mockMvc.perform(patch("/api/v1/links/%s".formatted(LINK_ID))
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateRequestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(expectedResponse.id().toString()))
                .andExpect(jsonPath("$.owner_id").value(expectedResponse.ownerId().toString()))
                .andExpect(jsonPath("$.original_link").value(expectedResponse.originalLink()))
                .andExpect(jsonPath("$.shorted_link").value(expectedResponse.shortedLink()))
                .andExpect(jsonPath("$.created_at").value(expectedResponse.createdAt().toString()));
    }

    @Test
    void updateById_shouldReturn400Status_onMissingLink() throws Exception {
        UpdateLinkRequest updateLinkRequest = buildUpdateLinkRequest();
        String updateRequestJson = objectMapper.writeValueAsString(updateLinkRequest);

        when(linkService.updateById(any(UUID.class), any(UpdateLinkRequest.class)))
                .thenThrow(LinkNotFoundException.class);

        mockMvc.perform(patch("/api/v1/links/%s".formatted(LINK_ID))
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateRequestJson))
                .andExpect(status().isNotFound());
    }

    @ParameterizedTest
    @MethodSource("provideAllUpdateRequestArguments")
    void updateById_shouldReturn400Status_onRequestValidationError(UpdateLinkRequest updateLinkRequest) throws Exception {
        String updateRequestJson = objectMapper.writeValueAsString(updateLinkRequest);

        mockMvc.perform(patch("/api/v1/links/%s".formatted(LINK_ID))
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateRequestJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteById_shouldDelete() throws Exception {
        mockMvc.perform(delete("/api/v1/links/%s".formatted(LINK_ID))
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(linkService).deleteById(LINK_ID);
    }

    static Stream<Arguments> provideAllCreateRequestArguments() {
        return Stream.of(
                Arguments.of(new CreateLinkRequest(null, null)),
                Arguments.of(new CreateLinkRequest(null, "")),
                Arguments.of(new CreateLinkRequest(null, "    "))
        );
    }

    static Stream<Arguments> provideAllUpdateRequestArguments() {
        return Stream.of(
                Arguments.of(new UpdateLinkRequest(null)),
                Arguments.of(new UpdateLinkRequest("")),
                Arguments.of(new UpdateLinkRequest("    "))
        );
    }
}
