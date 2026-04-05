package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.service.ScheduledUserDeletionService;
import ly.bit.clone.user.web.dto.ScheduleUserDeletionRequest;
import ly.bit.clone.user.web.dto.ScheduledUserDeletionDto;
import ly.bit.clone.user.entity.ScheduledUserDeletion;
import ly.bit.clone.user.web.mapper.ScheduledUserDeletionMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/scheduled-user-deletions")
@RequiredArgsConstructor
public class RestUserDeletionController {
    private final ScheduledUserDeletionService userDeletionService;
    private final ScheduledUserDeletionMapper deletionMapper;

    @PostMapping
    public ResponseEntity<ScheduledUserDeletionDto> create(@Valid @RequestBody ScheduleUserDeletionRequest createDeleteRequest) {
        ScheduledUserDeletion delayedDelete = userDeletionService.create(createDeleteRequest);
        ScheduledUserDeletionDto delayedDeleteDto = deletionMapper.toDto(delayedDelete);
        return ResponseEntity.status(HttpStatus.CREATED).body(delayedDeleteDto);
    }

    @GetMapping("/{deletionId}")
    public ResponseEntity<ScheduledUserDeletionDto> getById(@PathVariable("deletionId") UUID deletionId) {
        ScheduledUserDeletion delayedDelete = userDeletionService.getById(deletionId);
        ScheduledUserDeletionDto delayedDeleteDto = deletionMapper.toDto(delayedDelete);
        return ResponseEntity.ok(delayedDeleteDto);
    }

    @DeleteMapping("/{deletionId}")
    public ResponseEntity<Void> deleteById(@PathVariable("deletionId") UUID deletionId) {
        userDeletionService.deleteById(deletionId);
        return ResponseEntity.ok().build();
    }
}
