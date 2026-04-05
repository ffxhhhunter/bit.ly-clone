package ly.bit.clone.link.web.controller;

import ly.bit.clone.link.entity.Link;
import ly.bit.clone.link.service.LinkService;
import ly.bit.clone.link.web.dto.CreateLinkRequest;
import ly.bit.clone.link.web.dto.LinkResponse;
import ly.bit.clone.link.web.dto.UpdateLinkRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ly.bit.clone.link.web.mapper.LinkMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/links")
@RequiredArgsConstructor
public class RestLinkController {
    private final LinkService linkService;
    private final LinkMapper linkMapper;

    @PostMapping
    public ResponseEntity<LinkResponse> create(@RequestBody @Valid CreateLinkRequest createLinkRequest) {
        Link createdLink = linkService.create(createLinkRequest);
        LinkResponse linkResponse = linkMapper.toResponse(createdLink);
        return ResponseEntity.status(HttpStatus.CREATED).body(linkResponse);
    }

    @GetMapping("/{ownerId}")
    public ResponseEntity<List<LinkResponse>> getByOwnerId(@PathVariable("ownerId") UUID ownerId) {
        List<Link> linkList = linkService.getAllByOwnerId(ownerId);
        List<LinkResponse> linkResponseList = linkMapper.toResponseList(linkList);
        return ResponseEntity.ok(linkResponseList);
    }

    @PatchMapping("/{linkId}")
    public ResponseEntity<LinkResponse> update(@PathVariable("linkId") UUID linkId,
                                               @RequestBody @Valid UpdateLinkRequest updateLinkRequest) {
        Link updatedLink = linkService.updateById(linkId, updateLinkRequest);
        LinkResponse linkResponse = linkMapper.toResponse(updatedLink);
        return ResponseEntity.ok(linkResponse);
    }

    @DeleteMapping("/{linkId}")
    public ResponseEntity<Void> deleteById(@PathVariable("linkId") UUID linkId) {
        linkService.deleteById(linkId);
        return ResponseEntity.ok().build();
    }
}
