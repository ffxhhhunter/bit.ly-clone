package ly.bit.clone.statistics.application.external;

import ly.bit.clone.statistics.infrastructure.grpc.dto.LinkDto;

import java.util.List;
import java.util.UUID;

public interface ExternalLinkServiceClient {
    List<LinkDto> getAllByUserId(UUID userId);
}
