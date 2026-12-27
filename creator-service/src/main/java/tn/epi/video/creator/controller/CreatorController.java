package tn.epi.video.creator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.epi.video.creator.entity.Creator;
import tn.epi.video.creator.service.CreatorService;

import java.util.List;

@RestController
@RequestMapping("/creators")
@RequiredArgsConstructor
public class CreatorController {

    private final CreatorService creatorService;

    @PostMapping
    public ResponseEntity<Creator> create(@RequestBody Creator creator) {
        return ResponseEntity.ok(creatorService.create(creator));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Creator> getById(@PathVariable Long id) {
        return ResponseEntity.ok(creatorService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<Creator>> getAll() {
        return ResponseEntity.ok(creatorService.getAll());
    }

    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> exists(@PathVariable Long id) {
        return ResponseEntity.ok(creatorService.exists(id));
    }
}
