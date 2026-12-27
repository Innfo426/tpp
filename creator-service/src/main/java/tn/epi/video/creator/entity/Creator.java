package tn.epi.video.creator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "creators")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Creator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String bio;

    private String channelName;
}
