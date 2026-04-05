package ly.bit.clone.logging.controller;

import ly.bit.clone.logging.dto.LogLevel;
import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.technical.CreateTechnicalLogRequest;
import ly.bit.clone.logging.dto.technical.TechnicalLogDto;
import ly.bit.clone.logging.service.TechnicalLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/logs/technical-logs")
@RequiredArgsConstructor
public class TechnicalLoggingController {
    private final TechnicalLogService technicalLogService;

    @PostMapping
    public ResponseEntity<TechnicalLogDto> create(@RequestBody @Valid CreateTechnicalLogRequest createLogRequest) {
        TechnicalLogDto technicalLogDto = technicalLogService.create(createLogRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(technicalLogDto);
    }

    @GetMapping
    public ResponseEntity<List<TechnicalLogDto>> get(@RequestParam(name = "search-mode") SearchMode searchMode,
                                                     @RequestParam(name = "levels", required = false) List<LogLevel> levels,
                                                     @RequestParam(name = "service-names", required = false) List<String> serviceNames,
                                                     @RequestParam(name = "correlation-id", required = false) String correlationId,
                                                     @RequestParam(name = "from-date", required = false) Instant fromDate,
                                                     @RequestParam(name = "to-date", required = false) Instant toDate) {
        List<TechnicalLogDto> technicalLogDtoList = technicalLogService.get(
                searchMode, levels, serviceNames, correlationId, fromDate, toDate
        );

        return ResponseEntity.ok()
                .body(technicalLogDtoList);
    }
}
