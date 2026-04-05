package ly.bit.clone.user.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "user_statuses")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatusEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "value", nullable = false)
    private UserStatus value;
}
