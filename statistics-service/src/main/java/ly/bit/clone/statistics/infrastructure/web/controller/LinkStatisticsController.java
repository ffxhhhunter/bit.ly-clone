package ly.bit.clone.statistics.infrastructure.web.controller;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.application.use_case.BuildLinkStatisticsUseCase;
import ly.bit.clone.statistics.infrastructure.web.dto.link.LinkStatisticsResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/statistics/links/{linkId}")
@RequiredArgsConstructor
public class LinkStatisticsController {
    private final BuildLinkStatisticsUseCase buildLinkStatisticsUseCase;

    @GetMapping
    public ResponseEntity<LinkStatisticsResponse> getLinkStatistics(@PathVariable("linkId") UUID linkId) {
        LinkStatisticsResponse linkStatisticsResponse = buildLinkStatisticsUseCase.execute(linkId);
        return ResponseEntity.ok(linkStatisticsResponse);
    }
}
