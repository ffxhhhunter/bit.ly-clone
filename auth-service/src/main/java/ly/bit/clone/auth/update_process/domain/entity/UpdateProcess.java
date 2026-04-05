package ly.bit.clone.auth.update_process.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "update_process")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProcess {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "process_status_id")
    private ProcessStatusEntity processStatusEntity;

    @OneToOne
    @JoinColumn(name = "process_type_id")
    private ProcessTypeEntity processTypeEntity;

    @OneToOne
    @JoinColumn(name = "process_step_id")
    private ProcessStepEntity processStepEntity;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "attempts_left")
    private int attemptsLeft;

    @Column(name = "sent_email_code")
    private String sentEmailCode;

    @Column(name = "expires_at")
    private Instant expiresAt;
}
