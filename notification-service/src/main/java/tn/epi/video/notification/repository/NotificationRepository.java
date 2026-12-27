package tn.epi.video.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.epi.video.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
