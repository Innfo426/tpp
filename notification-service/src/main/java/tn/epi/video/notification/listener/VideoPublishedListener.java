package tn.epi.video.notification.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tn.epi.video.notification.config.RabbitConfig;
import tn.epi.video.notification.dto.VideoPublishedEvent;
import tn.epi.video.notification.entity.Notification;
import tn.epi.video.notification.repository.NotificationRepository;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class VideoPublishedListener {

    private final NotificationRepository notificationRepository;

    @RabbitListener(queues = RabbitConfig.VIDEO_PUBLISHED_QUEUE)
    public void handleVideoPublished(VideoPublishedEvent event) {
        log.info("Received video published event: {}", event);

        // Création d'une notification en base
        Notification notification = Notification.builder()
                .videoId(event.getVideoId())
                .title(event.getTitle())
                .creatorId(event.getCreatorId())
                .message("Nouvelle vidéo publiée : " + event.getTitle())
                .createdAt(LocalDateTime.now())
                .emailSent(true)
                .build();
        notificationRepository.save(notification);

        // Simulation d'envoi d'email (au lieu de juste afficher dans la console)
        sendEmailNotification(event);
    }

    private void sendEmailNotification(VideoPublishedEvent event) {
        // Dans un vrai projet : utiliser JavaMailSender
        log.info("=== EMAIL SENT ===");
        log.info("To: creator-{}@example.com", event.getCreatorId());
        log.info("Subject: Votre vidéo '{}' a été publiée avec succès !", event.getTitle());
        log.info("Body: Félicitations ! Votre vidéo (ID={}) est maintenant en ligne.", event.getVideoId());
        log.info("==================");
    }
}
