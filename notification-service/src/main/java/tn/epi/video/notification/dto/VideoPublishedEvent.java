package tn.epi.video.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoPublishedEvent {
    private Long videoId;
    private String title;
    private Long creatorId;
}
