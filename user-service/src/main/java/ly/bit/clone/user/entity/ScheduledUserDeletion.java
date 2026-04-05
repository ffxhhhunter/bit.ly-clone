package ly.bit.clone.user.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "scheduled_user_deletions")
public class ScheduledUserDeletion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "delete_date")
    private Instant deleteDate;

    public static ScheduledUserDeletion of(User userToDelete, Instant deleteDate) {
        return ScheduledUserDeletion.builder()
                .user(userToDelete)
                .deleteDate(deleteDate)
                .build();
    }
}
