package ly.bit.clone.statistics.infrastructure.grpc.mapper;

import ly.bit.clone.statistics.link.grpc.LinkStatisticsServiceOuterClass;
import ly.bit.clone.statistics.infrastructure.grpc.dto.LinkDto;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Component
public class GrpcLinkMapper {
    public LinkDto toDto(LinkStatisticsServiceOuterClass.LinkResponse linkResponse) {
        return new LinkDto(
                UUID.fromString(linkResponse.getId()),
                linkResponse.getOriginalLink(),
                linkResponse.getShortedLink(),
                Instant.parse(linkResponse.getCreatedAt())
        );
    }

    public List<LinkDto> toDtoList(LinkStatisticsServiceOuterClass.LinkListResponse linkListResponse) {
        return linkListResponse.getLinkResponsesList().stream().map(this::toDto).toList();
    }
}
