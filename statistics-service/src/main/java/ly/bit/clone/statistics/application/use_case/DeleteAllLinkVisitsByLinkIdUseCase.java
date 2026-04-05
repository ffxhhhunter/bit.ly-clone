package ly.bit.clone.statistics.application.use_case;

import lombok.RequiredArgsConstructor;
import ly.bit.clone.statistics.domain.repository.LinkVisitRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeleteAllLinkVisitsByLinkIdUseCase {
    private final LinkVisitRepository linkVisitRepository;

    @Transactional
    public void execute(UUID linkId) {
        linkVisitRepository.deleteAllByLinkId(linkId);
    }
}
