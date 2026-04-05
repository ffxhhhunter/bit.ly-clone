package ly.bit.clone.link.service;

import ly.bit.clone.link.entity.Link;
import ly.bit.clone.link.exception.LinkNotFoundException;
import ly.bit.clone.link.exception.PremiumRequiredException;
import ly.bit.clone.link.external.client.ExternalUserServiceClient;
import ly.bit.clone.link.external.dto.UserDto;
import ly.bit.clone.link.repository.LinkRepository;
import ly.bit.clone.link.util.ShortedLinkGenerator;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.UpdateLinkRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static util.TestResources.*;

@ExtendWith(MockitoExtension.class)
public class LinkServiceTest {
    @Mock
    private LinkRepository linkRepository;

    @Mock
    private ShortedLinkGenerator shortedLinkGenerator;

    @Mock
    private ExternalUserServiceClient externalUserServiceClient;

    @InjectMocks
    private LinkService linkService;

    @Test
    void create_shouldSave() {
        CreateLinkRequest createLinkRequest = buildCreateLinkRequest();
        UserDto userDto = buildUserDto();
        Link expectedLink = buildStockLink();

        when(linkRepository.countByOwnerId(OWNER_ID))
                .thenReturn(0L);
        when(externalUserServiceClient.getUserById(OWNER_ID))
                .thenReturn(userDto);
        when(shortedLinkGenerator.generateShortedLink())
                .thenReturn(SHORTED_LINK);
        when(linkRepository.saveAndFlush(any(Link.class)))
                .thenReturn(expectedLink);

        Link resultedLink = linkService.create(createLinkRequest);

        assertEquals(expectedLink, resultedLink);
    }

    @Test
    void create_shouldThrow_onPremiumRequired() {
        CreateLinkRequest createLinkRequest = buildCreateLinkRequest();
        UserDto userDto = buildUserDto();

        when(linkRepository.countByOwnerId(OWNER_ID))
                .thenReturn(10L);
        when(externalUserServiceClient.getUserById(OWNER_ID))
                .thenReturn(userDto);

        PremiumRequiredException exception = assertThrows(
                PremiumRequiredException.class,
                () -> linkService.create(createLinkRequest)
        );

        assertEquals("Premium required", exception.getMessage());
    }

    @Test
    void getById_shouldReturnLink() {
        Link expectedLink = buildStockLink();

        when(linkRepository.findById(LINK_ID))
                .thenReturn(Optional.of(expectedLink));

        Link resultedLink = linkService.getById(LINK_ID);

        assertEquals(expectedLink, resultedLink);
    }

    @Test
    void getById_shouldThrow_onMissingLink() {
        when(linkRepository.findById(LINK_ID))
                .thenReturn(Optional.empty());

        LinkNotFoundException exception = assertThrows(
                LinkNotFoundException.class,
                () -> linkService.getById(LINK_ID)
        );

        assertEquals("Link not found", exception.getMessage());
    }

    @Test
    void getByShortedLink_shouldReturnLink() {
        Link expectedLink = buildStockLink();

        when(linkRepository.findByShortedLink(SHORTED_LINK))
                .thenReturn(Optional.of(expectedLink));

        Link resultedLink = linkService.getByShortedLink(SHORTED_LINK);

        assertEquals(expectedLink, resultedLink);
    }

    @Test
    void getByShortedLink_shouldThrow_onMissingLink() {
        when(linkRepository.findByShortedLink(SHORTED_LINK))
                .thenReturn(Optional.empty());

        LinkNotFoundException exception = assertThrows(
                LinkNotFoundException.class,
                () -> linkService.getByShortedLink(SHORTED_LINK)
        );

        assertEquals("Link not found", exception.getMessage());
    }

    @Test
    void getAllByOwnerId_shouldReturnLinkList() {
        List<Link> expectedLinkList = List.of(buildStockLink());

        when(linkRepository.findAllByOwnerId(OWNER_ID))
                .thenReturn(expectedLinkList);

        List<Link> resultedLinkList = linkService.getAllByOwnerId(OWNER_ID);

        assertEquals(expectedLinkList, resultedLinkList);
    }

    @Test
    void getAllByOwnerId_shouldReturnEmptyList() {
        List<Link> expectedLinkList = List.of();

        when(linkRepository.findAllByOwnerId(OWNER_ID))
                .thenReturn(expectedLinkList);

        List<Link> resultedLinkList = linkService.getAllByOwnerId(OWNER_ID);

        assertEquals(expectedLinkList, resultedLinkList);
    }

    @Test
    void updateById_shouldSave() {
        UpdateLinkRequest updateLinkRequest = buildUpdateLinkRequest();
        Link stockLink = buildStockLink();
        Link expectedLink = buildUpdatedLink();

        when(linkRepository.findById(LINK_ID))
                .thenReturn(Optional.of(stockLink));
        when(linkRepository.saveAndFlush(stockLink))
                .thenReturn(expectedLink);

        Link resultedLink = linkService.updateById(LINK_ID, updateLinkRequest);

        assertEquals(expectedLink, resultedLink);
    }

    @Test
    void updateById_shouldThrow_onMissingLink() {
        UpdateLinkRequest updateLinkRequest = buildUpdateLinkRequest();

        when(linkRepository.findById(LINK_ID))
                .thenReturn(Optional.empty());

        LinkNotFoundException exception = assertThrows(
                LinkNotFoundException.class,
                () -> linkService.updateById(LINK_ID, updateLinkRequest)
        );

        assertEquals("Link not found", exception.getMessage());
    }

    @Test
    void deleteById_shouldDelete() {
        linkService.deleteById(LINK_ID);

        verify(linkRepository).deleteById(LINK_ID);
    }
}
