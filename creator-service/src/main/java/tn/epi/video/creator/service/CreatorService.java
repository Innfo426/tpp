package tn.epi.video.creator.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.epi.video.creator.entity.Creator;
import tn.epi.video.creator.repository.CreatorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CreatorService {

    private final CreatorRepository creatorRepository;

    public Creator create(Creator creator) {
        return creatorRepository.save(creator);
    }

    public Creator getById(Long id) {
        return creatorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Creator not found: " + id));
    }

    public List<Creator> getAll() {
        return creatorRepository.findAll();
    }

    public boolean exists(Long id) {
        return creatorRepository.existsById(id);
    }
}
