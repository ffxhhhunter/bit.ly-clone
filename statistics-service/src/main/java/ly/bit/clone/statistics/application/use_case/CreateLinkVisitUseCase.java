package ly.bit.clone.statistics.application.use_case;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.application.use_case.command.CreateLinkVisitCommand;
import ly.bit.clone.statistics.domain.entity.LinkVisit;
import ly.bit.clone.statistics.domain.repository.LinkVisitRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class CreateLinkVisitUseCase {
    private final LinkVisitRepository linkVisitRepository;

    @Transactional
    public LinkVisit execute(CreateLinkVisitCommand createLinkVisitCommand) {
        String country = mapToCountry(createLinkVisitCommand.ipAddress());
        String identityHash = createIdentityHash(createLinkVisitCommand.userAgent(), createLinkVisitCommand.ipAddress());

        LinkVisit linkVisit = LinkVisit.builder()
                .identityHash(identityHash)
                .country(country)
                .timestamp(createLinkVisitCommand.timestamp())
                .linkId(createLinkVisitCommand.linkId())
                .build();

        return linkVisitRepository.saveAndFlush(linkVisit);
    }

    private String mapToCountry(String ipAddress) {
        return "Country";
    }

    private String createIdentityHash(String userAgent, String ipAddress) {
        return userAgent + ipAddress;
    }
}
