package ly.bit.clone.statistics.infrastructure.web.controller;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.application.use_case.BuildUserStatisticsUseCase;
import ly.bit.clone.statistics.infrastructure.web.dto.user.UserStatisticsResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/statistics/users/{userId}")
@RequiredArgsConstructor
public class UserStatisticsController {
    private final BuildUserStatisticsUseCase buildUserStatisticsUseCase;

    @GetMapping
    public ResponseEntity<UserStatisticsResponse> getUserStatistics(@PathVariable("userId") UUID userId) {
        UserStatisticsResponse userStatisticsResponse = buildUserStatisticsUseCase.execute(userId);
        return ResponseEntity.ok(userStatisticsResponse);
    }
}
