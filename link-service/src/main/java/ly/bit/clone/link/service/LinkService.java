package ly.bit.clone.link.service;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.link.config.LinkServiceProperties;
import ly.bit.clone.link.exception.LinkNotFoundException;
import ly.bit.clone.link.exception.PremiumRequiredException;
import ly.bit.clone.link.entity.Link;
import ly.bit.clone.link.external.client.ExternalUserServiceClient;
import ly.bit.clone.link.external.dto.UserDto;
import ly.bit.clone.link.util.ShortedLinkGenerator;
import ly.bit.clone.link.repository.LinkRepository;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.UpdateLinkRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LinkService {
    private final LinkRepository linkRepository;
    private final ShortedLinkGenerator shortedLinkGenerator;
    private final ExternalUserServiceClient externalUserServiceClient;
    private final LinkServiceProperties linkServiceProperties;

    @Transactional
    public Link create(CreateLinkRequest createLinkRequest) {
        checkPremium(createLinkRequest.ownerId());

        Link link = Link.builder()
                .ownerId(createLinkRequest.ownerId())
                .originalLink(createLinkRequest.originalLink())
                .shortedLink(shortedLinkGenerator.generateShortedLink())
                .build();

        return linkRepository.saveAndFlush(link);
    }

    private void checkPremium(UUID ownerId) {
        long existingUserLinksCount = linkRepository.countByOwnerId(ownerId);

        if (existingUserLinksCount >= linkServiceProperties.getPremiumLinkCreationThreshold()) {
            UserDto userDto = externalUserServiceClient.getUserById(ownerId);

            if (!userDto.isPremium()) {
                throw new PremiumRequiredException();
            }
        }
    }

    @Transactional
    public Link getById(UUID linkId) {
        return linkRepository.findById(linkId)
                .orElseThrow(LinkNotFoundException::new);
    }

    @Transactional
    public Link getByShortedLink(String shortedLink) {
        return linkRepository.findByShortedLink(shortedLink)
                .orElseThrow(LinkNotFoundException::new);
    }

    @Transactional
    public List<Link> getAllByOwnerId(UUID ownerId) {
        return linkRepository.findAllByOwnerId(ownerId);
    }

    @Transactional
    public Link updateById(UUID linkId, UpdateLinkRequest updateLinkRequest) {
        Link link = getById(linkId);
        link.setOriginalLink(updateLinkRequest.originalLink());
        return linkRepository.saveAndFlush(link);
    }

    @Transactional
    public void deleteById(UUID linkId) {
        linkRepository.deleteById(linkId);
    }
}
