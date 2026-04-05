package util;

import ly.bit.clone.link.external.dto.UserDto;
import ly.bit.clone.link.external.dto.UserStatus;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.LinkResponse;
import ly.bit.clone.link.web.dto.UpdateLinkRequest;
import ly.bit.clone.link.entity.Link;

import java.time.Instant;
import java.util.UUID;

public class TestResources {
    public static final UUID OWNER_ID = UUID.randomUUID();
    public static final UUID LINK_ID = UUID.randomUUID();

    public static final String ORIGINAL_LINK = "https://google.com";
    public static final String NEW_ORIGINAL_LINK = "https://facebook.com";
    public static final String SHORTED_LINK = "shorted";

    public static final Instant CREATED_AT = Instant.now();

    public static CreateLinkRequest buildCreateLinkRequest() {
        return new CreateLinkRequest(OWNER_ID, ORIGINAL_LINK);
    }

    public static UpdateLinkRequest buildUpdateLinkRequest() {
        return new UpdateLinkRequest(NEW_ORIGINAL_LINK);
    }

    public static UpdateLinkRequest buildUpdateLinkRequest(String originalLink) {
        return new UpdateLinkRequest(originalLink);
    }

    public static LinkResponse buildStockLinkResponse() {
        return new LinkResponse(LINK_ID, OWNER_ID, ORIGINAL_LINK, SHORTED_LINK, CREATED_AT);
    }

    public static LinkResponse buildUpdatedLinkResponse() {
        return new LinkResponse(LINK_ID, OWNER_ID, NEW_ORIGINAL_LINK, SHORTED_LINK, CREATED_AT);
    }

    public static UserDto buildUserDto() {
        return new UserDto(OWNER_ID, false, UserStatus.ACTIVE, Instant.now());
    }

    public static Link buildStockLink() {
        return Link.builder()
                .id(LINK_ID)
                .ownerId(OWNER_ID)
                .originalLink(ORIGINAL_LINK)
                .shortedLink(SHORTED_LINK)
                .createdAt(CREATED_AT)
                .build();
    }

    public static Link buildUpdatedLink() {
        return Link.builder()
                .id(LINK_ID)
                .ownerId(OWNER_ID)
                .originalLink(NEW_ORIGINAL_LINK)
                .shortedLink(SHORTED_LINK)
                .createdAt(CREATED_AT)
                .build();
    }
}
