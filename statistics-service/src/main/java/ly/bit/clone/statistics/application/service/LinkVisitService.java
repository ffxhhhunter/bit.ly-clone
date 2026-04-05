package ly.bit.clone.statistics.application.service;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.domain.entity.LinkVisit;
import ly.bit.clone.statistics.domain.repository.LinkVisitRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class LinkVisitService {
    private final LinkVisitRepository linkVisitRepository;

    @Transactional
    public List<LinkVisit> getAllByLinkId(UUID linkId) {
        return linkVisitRepository.findAllByLinkId(linkId);
    }

    @Transactional
    public long getOverallClicksCountByLinkId(UUID linkId) {
        return linkVisitRepository.countByLinkId(linkId);
    }
}
