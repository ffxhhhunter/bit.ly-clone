package ly.bit.clone.statistics.application.use_case;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.application.service.LinkVisitService;
import ly.bit.clone.statistics.application.external.ExternalLinkServiceClient;
import ly.bit.clone.statistics.infrastructure.grpc.dto.LinkDto;
import ly.bit.clone.statistics.infrastructure.web.dto.user.LinkConversionResponse;
import ly.bit.clone.statistics.infrastructure.web.dto.user.UserStatisticsResponse;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BuildUserStatisticsUseCase {
    private final ExternalLinkServiceClient externalLinkServiceClient;
    private final LinkVisitService linkVisitService;

    @Transactional
    public UserStatisticsResponse execute(UUID userId) {
        List<LinkDto> linkDtoList = externalLinkServiceClient.getAllByUserId(userId);
        long overallClicksCount = getOverallClicksCount(linkDtoList);

        return new UserStatisticsResponse(
                createLinkConversion(linkDtoList),
                overallClicksCount,
                linkDtoList.size() / overallClicksCount
        );
    }

    private LinkConversionResponse createLinkConversion(List<LinkDto> linkDtoList) {
        long clickedLinks = linkDtoList.stream()
                .filter(linkDto ->
                        linkVisitService.getOverallClicksCountByLinkId(linkDto.id()) > 0)
                .count();

        return new LinkConversionResponse(
                (long) linkDtoList.size(),
                clickedLinks
        );
    }

    private long getOverallClicksCount(List<LinkDto> linkDtoList) {
        return linkDtoList.stream()
                .map(linkDto -> linkVisitService.getOverallClicksCountByLinkId(linkDto.id()))
                .mapToLong(Long::longValue)
                .sum();
    }
}
