package ly.bit.clone.statistics.infrastructure.grpc.client;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.link.grpc.LinkServiceGrpc;
import ly.bit.clone.statistics.link.grpc.LinkStatisticsServiceOuterClass;
import ly.bit.clone.statistics.application.external.ExternalLinkServiceClient;
import ly.bit.clone.statistics.infrastructure.grpc.dto.LinkDto;
import ly.bit.clone.statistics.infrastructure.grpc.mapper.GrpcLinkMapper;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GrpcLinkServiceClient implements ExternalLinkServiceClient {
    @GrpcClient("linkService")
    private final LinkServiceGrpc.LinkServiceBlockingStub linkServiceBlockingStub;

    private final GrpcLinkMapper grpcLinkMapper;

    @Override
    public List<LinkDto> getAllByUserId(UUID userId) {
        LinkStatisticsServiceOuterClass.GetAllLinksByUserIdRequest request = LinkStatisticsServiceOuterClass.GetAllLinksByUserIdRequest.newBuilder()
                .setUserId(userId.toString())
                .build();
        LinkStatisticsServiceOuterClass.LinkListResponse linkListResponse = linkServiceBlockingStub.getAllByUserId(request);
        return grpcLinkMapper.toDtoList(linkListResponse);
    }
}
