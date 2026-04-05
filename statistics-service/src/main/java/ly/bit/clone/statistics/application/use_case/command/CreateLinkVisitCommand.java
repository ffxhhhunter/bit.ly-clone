package ly.bit.clone.statistics.application.use_case.command;

import java.time.Instant;
import java.util.UUID;

public record CreateLinkVisitCommand(String userAgent,
                                     String ipAddress,
                                     Instant timestamp,
                                     UUID linkId) {
}
