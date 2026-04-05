package ly.bit.clone.logging.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "business_log", indexes = {
        @Index(name = "idx_business_log_service_name", columnList = "service_name"),
        @Index(name = "idx_business_log_action", columnList = "action"),
        @Index(name = "idx_business_log_user_id", columnList = "user_id"),
        @Index(name = "idx_business_log_correlation_id", columnList = "correlation_id"),
        @Index(name = "idx_business_log_timestamp", columnList = "timestamp")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class BusinessLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_name", nullable = false, length = 64)
    private String serviceName;

    @Column(name = "action", nullable = false, length = 100)
    private String action;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "correlation_id", nullable = false, length = 64)
    private String correlationId;

    @Column(name = "timestamp", nullable = false)
    private Instant timestamp;

    @PrePersist
    private void prePersist() {
        this.timestamp = Instant.now();
    }
}
