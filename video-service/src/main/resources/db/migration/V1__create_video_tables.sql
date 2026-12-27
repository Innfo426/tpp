CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(500)
);

CREATE TABLE videos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(1000),
    url VARCHAR(500),
    duration_seconds BIGINT,
    creator_id BIGINT NOT NULL,
    category_id BIGINT,
    published_at TIMESTAMP,
    published BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

INSERT INTO categories (name, description) VALUES ('Tutorial', 'Educational tutorials');
INSERT INTO categories (name, description) VALUES ('Entertainment', 'Fun and entertainment videos');
INSERT INTO categories (name, description) VALUES ('Tech', 'Technology related content');
