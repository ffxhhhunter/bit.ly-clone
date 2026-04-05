package ly.bit.clone.logging.entity;

import ly.bit.clone.logging.dto.LogLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "technical_log", indexes = {
        @Index(name = "idx_technical_log_level", columnList = "level"),
        @Index(name = "idx_technical_log_service_name", columnList = "service_name"),
        @Index(name = "idx_technical_log_correlation_id", columnList = "correlation_id")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TechnicalLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "level", nullable = false, length = 20)
    private LogLevel level;

    @Column(name = "service_name", nullable = false, length = 64)
    private String serviceName;

    @Column(name = "cause", nullable = false)
    private String cause;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "stacktrace", nullable = false, length = 500)
    private String stacktrace;

    @Column(name = "correlation_id", nullable = false, length = 64)
    private String correlationId;

    @Column(name = "timestamp", nullable = false)
    private Instant timestamp;

    @PrePersist
    private void prePersist() {
        timestamp = Instant.now();
    }
}
