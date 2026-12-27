package tn.epi.video.video.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VideoPublishedEvent {
    private Long videoId;
    private String title;
    private Long creatorId;
}
