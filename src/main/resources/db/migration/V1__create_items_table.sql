CREATE TABLE IF NOT EXISTS items (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    difficulty SMALLINT NOT NULL CHECK(difficulty BETWEEN 1 AND 5)
);

-- Индексы для быстрого поиска
CREATE INDEX idx_items_difficulty ON items(difficulty);
CREATE INDEX idx_items_title ON items(title);