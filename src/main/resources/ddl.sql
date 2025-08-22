-- Таблица пользователей
CREATE TABLE users
(
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100),
    email VARCHAR(100) UNIQUE
);

-- Таблица профилей
CREATE TABLE profiles
(
    id         SERIAL PRIMARY KEY,
    user_id    INT UNIQUE NOT NULL,
    bio        TEXT,
    birth_date DATE,
    create_at  TIMESTAMP DEFAULT NOW(),
    is_active  BOOLEAN   DEFAULT TRUE,
    height     DECIMAL(5, 2),
    avatar     BYTEA,
    FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);
-- Таблица постов
CREATE TABLE posts
(
    id         SERIAL PRIMARY KEY,
    user_id    INT NOT NULL,
    title      VARCHAR(200),
    content    TEXT,
    created_at TIMESTAMP DEFAULT NOW(),
    is_public  BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

-- Таблица настроек пользователя
CREATE TABLE user_preferences (
                                  id SERIAL PRIMARY KEY,
                                  user_id INT UNIQUE NOT NULL,
                                  theme VARCHAR(20) DEFAULT 'light', -- enum: light, dark, auto
                                  language VARCHAR(10) DEFAULT 'en',
                                  metadata JSON, -- например: {"notifications": {"email": true, "push": false}}
                                  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

ALTER TABLE profiles
    ADD COLUMN country VARCHAR(50),
    ADD COLUMN city VARCHAR(50),
    ADD COLUMN street VARCHAR(100),
    ADD COLUMN home VARCHAR(20);

ALTER TABLE posts ADD COLUMN updated_at TIMESTAMP;

ALTER TABLE profiles RENAME COLUMN birth_date TO birth_date_old;
ALTER TABLE profiles ADD COLUMN birth_date VARCHAR(10);

