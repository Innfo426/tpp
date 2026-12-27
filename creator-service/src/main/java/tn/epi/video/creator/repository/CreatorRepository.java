package tn.epi.video.creator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.epi.video.creator.entity.Creator;

import java.util.Optional;

public interface CreatorRepository extends JpaRepository<Creator, Long> {
    Optional<Creator> findByEmail(String email);
    boolean existsById(Long id);
}
