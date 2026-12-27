package tn.epi.video.video.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.epi.video.video.entity.Video;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByCreatorId(Long creatorId);
}
