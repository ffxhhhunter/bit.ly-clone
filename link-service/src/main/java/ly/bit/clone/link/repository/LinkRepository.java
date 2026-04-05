package ly.bit.clone.link.repository;

import ly.bit.clone.link.entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LinkRepository extends JpaRepository<Link, UUID> {
    Optional<Link> findByShortedLink(String shortedLink);
    List<Link> findAllByOwnerId(UUID ownerId);
    long countByOwnerId(UUID userId);
}
