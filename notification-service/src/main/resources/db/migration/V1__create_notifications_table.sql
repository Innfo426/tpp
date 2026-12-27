CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    video_id BIGINT,
    title VARCHAR(255),
    creator_id BIGINT,
    message VARCHAR(500),
    created_at TIMESTAMP,
    email_sent BOOLEAN DEFAULT FALSE
);
