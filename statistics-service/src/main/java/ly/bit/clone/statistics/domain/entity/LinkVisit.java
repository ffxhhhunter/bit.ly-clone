package ly.bit.clone.statistics.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "link_visit")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LinkVisit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "identity_hash")
    private String identityHash;

    @Column(name = "country")
    private String country;

    @Column(name = "timestamp")
    private Instant timestamp;

    @Column(name = "link_id")
    private UUID linkId;
}
