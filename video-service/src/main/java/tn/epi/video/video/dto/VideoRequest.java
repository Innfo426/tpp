package tn.epi.video.video.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VideoRequest {
    @NotBlank
    private String title;
    private String description;
    private String url;
    private Long durationSeconds;
    @NotNull
    private Long creatorId;
    private Long categoryId;
    private boolean published = true;
}
