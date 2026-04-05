package ly.bit.clone.statistics.application.use_case;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.application.service.LinkVisitService;
import ly.bit.clone.statistics.domain.entity.LinkVisit;
import ly.bit.clone.statistics.infrastructure.web.dto.link.CountryVisitEntry;
import ly.bit.clone.statistics.infrastructure.web.dto.link.LinkStatisticsResponse;
import ly.bit.clone.statistics.infrastructure.web.dto.link.TimestampVisitEntry;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BuildLinkStatisticsUseCase {
    private final LinkVisitService linkVisitService;

    @Transactional
    public LinkStatisticsResponse execute(UUID linkId) {
        List<LinkVisit> linkVisits = linkVisitService.getAllByLinkId(linkId);

        return new LinkStatisticsResponse(
                linkVisits.size(),
                getUniqueClicksCount(linkVisits),
                getLastClickTimestamp(linkVisits),
                createTimestampVisitsGraph(linkVisits),
                createCountryVisitsGraph(linkVisits)
        );
    }

    private Integer getUniqueClicksCount(List<LinkVisit> linkVisits) {
        Set<String> uniqueIdentities = new HashSet<>();
        linkVisits.forEach(linkVisit -> uniqueIdentities.add(linkVisit.getIdentityHash()));
        return uniqueIdentities.size();
    }

    private Instant getLastClickTimestamp(List<LinkVisit> linkVisits) {
        return linkVisits.stream()
                .max(Comparator.comparing(LinkVisit::getTimestamp))
                .map(LinkVisit::getTimestamp)
                .orElse(null);
    }

    private List<TimestampVisitEntry> createTimestampVisitsGraph(List<LinkVisit> linkVisits) {
        return linkVisits.stream()
                .collect(Collectors.groupingBy(linkVisit ->
                        linkVisit.getTimestamp().truncatedTo(ChronoUnit.HOURS)))
                .entrySet().stream()
                .map(timestampListEntry -> new TimestampVisitEntry(
                        timestampListEntry.getKey(),
                        timestampListEntry.getValue().size()))
                .toList();
    }

    private List<CountryVisitEntry> createCountryVisitsGraph(List<LinkVisit> linkVisits) {
        return linkVisits.stream()
                .collect(Collectors.groupingBy(LinkVisit::getCountry))
                .entrySet().stream()
                .map(countryListEntry -> new CountryVisitEntry(
                        countryListEntry.getKey(),
                        countryListEntry.getValue().size()
                ))
                .toList();
    }
}
