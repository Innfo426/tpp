package tn.epi.video.video.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.epi.video.video.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
