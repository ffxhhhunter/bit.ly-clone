package ly.bit.clone.auth.core.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Entity
@Table(name = "user_credentials")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCredentials {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "username", unique = true, nullable = false, length = 25)
    private String username;

    @Column(name = "email", unique = true, nullable = false, length = 50)
    private String email;

    @Column(name = "password", nullable = false, length = 150)
    private String password;

    @OneToMany(fetch = FetchType.EAGER)
    private Set<UserRoleEntity> userRoleEntities = new HashSet<>();

    public void addUserRoleEntity(UserRoleEntity userRoleEntity) {
        this.userRoleEntities.add(userRoleEntity);
    }
}
