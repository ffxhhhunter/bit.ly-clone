package ly.bit.clone.logging.controller;

import ly.bit.clone.logging.dto.SearchMode;
import ly.bit.clone.logging.dto.business.BusinessLogDto;
import ly.bit.clone.logging.dto.business.CreateBusinessLogRequest;
import ly.bit.clone.logging.service.BusinessLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/logs/business-logs")
@RequiredArgsConstructor
@Tag(name = "BusinessLog", description = "Business logs management")
public class BusinessLoggingController {
    private final BusinessLogService businessLogService;

    @Operation(
            summary = "Create a business log"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "The business log is created"),
            @ApiResponse(responseCode = "400", description = "The business log is not created due to validation error"),
    })
    @PostMapping
    public ResponseEntity<BusinessLogDto> create(@RequestBody @Valid CreateBusinessLogRequest createLogRequest) {
        BusinessLogDto businessLogDto = businessLogService.create(createLogRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(businessLogDto);
    }

    @Operation(
            summary = "Retrieve business logs according to specified url parameters"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "")
    })
    @GetMapping
    public ResponseEntity<List<BusinessLogDto>> get(@RequestParam(name = "search-mode") SearchMode searchMode,
                                                    @RequestParam(name = "service-names", required = false) List<String> serviceNames,
                                                    @RequestParam(name = "user-ids", required = false) List<Long> userIds,
                                                    @RequestParam(name = "correlation-id", required = false) String correlationId,
                                                    @RequestParam(name = "from-date", required = false) Instant fromDate,
                                                    @RequestParam(name = "to-date", required = false) Instant toDate) {
        List<BusinessLogDto> businessLogDtoList = businessLogService.get(
                searchMode, serviceNames, userIds, correlationId, fromDate, toDate
        );

        return ResponseEntity.ok()
                .body(businessLogDtoList);
    }
}
