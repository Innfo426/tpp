package tn.epi.video.video.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.epi.video.video.dto.VideoRequest;
import tn.epi.video.video.dto.VideoResponse;
import tn.epi.video.video.entity.Category;
import tn.epi.video.video.repository.CategoryRepository;
import tn.epi.video.video.service.VideoService;

import java.util.List;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;
    private final CategoryRepository categoryRepository;

    @PostMapping
    public ResponseEntity<VideoResponse> create(@Valid @RequestBody VideoRequest request) {
        return ResponseEntity.ok(videoService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(videoService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<VideoResponse>> getAll() {
        return ResponseEntity.ok(videoService.getAll());
    }

    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryRepository.save(category));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }
}
