package ly.bit.clone.statistics.infrastructure.grpc.service;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.application.use_case.CreateLinkVisitUseCase;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GrpcLinkStatisticsService {
    private final CreateLinkVisitUseCase createLinkVisitUseCase;


}
