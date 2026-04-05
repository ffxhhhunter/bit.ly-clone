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
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "is_premium", nullable = false)
    private boolean isPremium;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "status", nullable = false)
    private UserStatusEntity userStatusEntity;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static User createUser(UserStatusEntity userStatusEntity) {
        return User.builder()
                .isPremium(false)
                .userStatusEntity(userStatusEntity)
                .createdAt(Instant.now())
                .build();
    }
}
