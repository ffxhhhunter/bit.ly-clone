package ly.bit.clone.auth.update_process.infrastructure.web.controller;

import ly.bit.clone.auth.update_process.application.query_handler.GetUpdateProcessByIdQueryHandler;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.EditUpdateProcessRequest;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.UpdateProcessDto;
import ly.bit.clone.auth.update_process.infrastructure.web.dto.CreateUpdateProcessRequest;
import ly.bit.clone.auth.update_process.domain.entity.UpdateProcess;
import ly.bit.clone.auth.update_process.infrastructure.web.mapper.UpdateProcessMapper;
import ly.bit.clone.auth.update_process.application.use_case.CreateUpdateProcessUseCase;
import ly.bit.clone.auth.update_process.application.use_case.DeleteUpdateProcessUseCase;
import ly.bit.clone.auth.update_process.application.use_case.EditUpdateProcessUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth/credentials/update-processes")
@RequiredArgsConstructor
public class UpdateProcessController {
    private final CreateUpdateProcessUseCase createUpdateProcessUseCase;
    private final GetUpdateProcessByIdQueryHandler getUpdateProcessByIdQueryHandler;
    private final EditUpdateProcessUseCase editUpdateProcessUseCase;
    private final DeleteUpdateProcessUseCase deleteUpdateProcessUseCase;
    private final UpdateProcessMapper updateProcessMapper;

    @PostMapping
    public ResponseEntity<UpdateProcessDto> create(@RequestBody CreateUpdateProcessRequest createUpdateProcessRequest) {
        UpdateProcess createdUpdateProcess = createUpdateProcessUseCase.execute(createUpdateProcessRequest);
        UpdateProcessDto updateProcessDto = updateProcessMapper.toDto(createdUpdateProcess);
        return ResponseEntity.ok(updateProcessDto);
    }

    @GetMapping("/{processId}")
    public ResponseEntity<UpdateProcessDto> getById(@PathVariable("processId") UUID processId) {
        UpdateProcess updateProcess = getUpdateProcessByIdQueryHandler.handle(processId);
        UpdateProcessDto updateProcessDto = updateProcessMapper.toDto(updateProcess);
        return ResponseEntity.ok(updateProcessDto);
    }

    @PatchMapping("/{processId}")
    public ResponseEntity<UpdateProcessDto> update(@PathVariable("processId") UUID processId,
                                                   @RequestBody EditUpdateProcessRequest editRequest) {
        UpdateProcess updateProcess = editUpdateProcessUseCase.execute(processId, editRequest);
        UpdateProcessDto updateProcessDto = updateProcessMapper.toDto(updateProcess);
        return ResponseEntity.ok(updateProcessDto);
    }

    @DeleteMapping("/{processId}")
    public ResponseEntity<Void> delete(@PathVariable("processId") UUID processId) {
        deleteUpdateProcessUseCase.execute(processId);
        return ResponseEntity.ok().build();
    }
}
