package tn.epi.video.video.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import tn.epi.video.video.client.CreatorClient;
import tn.epi.video.video.config.RabbitConfig;
import tn.epi.video.video.dto.VideoPublishedEvent;
import tn.epi.video.video.dto.VideoRequest;
import tn.epi.video.video.dto.VideoResponse;
import tn.epi.video.video.entity.Category;
import tn.epi.video.video.entity.Video;
import tn.epi.video.video.repository.CategoryRepository;
import tn.epi.video.video.repository.VideoRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;
    private final CategoryRepository categoryRepository;
    private final CreatorClient creatorClient;
    private final RabbitTemplate rabbitTemplate;

    public VideoResponse create(VideoRequest request) {
        // Communication synchrone : vérification existence du créateur via OpenFeign
        Boolean exists = creatorClient.exists(request.getCreatorId());
        if (exists == null || !exists) {
            throw new RuntimeException("Creator not found: " + request.getCreatorId());
        }

        Category category = null;
        if (request.getCategoryId() != null) {
            category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
        }

        Video video = Video.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .url(request.getUrl())
                .durationSeconds(request.getDurationSeconds())
                .creatorId(request.getCreatorId())
                .category(category)
                .published(request.isPublished())
                .publishedAt(request.isPublished() ? LocalDateTime.now() : null)
                .build();

        video = videoRepository.save(video);

        // Communication asynchrone : publication d'un événement RabbitMQ
        if (video.isPublished()) {
            VideoPublishedEvent event = VideoPublishedEvent.builder()
                    .videoId(video.getId())
                    .title(video.getTitle())
                    .creatorId(video.getCreatorId())
                    .build();
            rabbitTemplate.convertAndSend(RabbitConfig.VIDEO_PUBLISHED_QUEUE, event);
        }

        return toResponse(video);
    }

    public VideoResponse getById(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found: " + id));
        return toResponse(video);
    }

    public List<VideoResponse> getAll() {
        return videoRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private VideoResponse toResponse(Video video) {
        return VideoResponse.builder()
                .id(video.getId())
                .title(video.getTitle())
                .description(video.getDescription())
                .url(video.getUrl())
                .durationSeconds(video.getDurationSeconds())
                .creatorId(video.getCreatorId())
                .categoryName(video.getCategory() != null ? video.getCategory().getName() : null)
                .publishedAt(video.getPublishedAt())
                .published(video.isPublished())
                .build();
    }
}
