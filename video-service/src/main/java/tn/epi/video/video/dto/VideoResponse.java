package tn.epi.video.video.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class VideoResponse {
    private Long id;
    private String title;
    private String description;
    private String url;
    private Long durationSeconds;
    private Long creatorId;
    private String categoryName;
    private LocalDateTime publishedAt;
    private boolean published;
}
