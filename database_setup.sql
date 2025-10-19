-- Создание базы данных для Minecraft Test Mod
-- Выполните этот скрипт от имени суперпользователя PostgreSQL

-- Создание базы данных
CREATE DATABASE minecraft_test;

-- Создание пользователя
CREATE USER minecraft_user WITH PASSWORD 'minecraft_password';

-- Предоставление прав на базу данных
GRANT ALL PRIVILEGES ON DATABASE minecraft_test TO minecraft_user;

-- Подключение к созданной базе данных
\c minecraft_test;

-- Создание таблицы сообщений
-- (Эта таблица будет создана автоматически Hibernate при первом запуске,
-- но вы можете создать её вручную для тестирования)
CREATE TABLE IF NOT EXISTS messages (
    id SERIAL PRIMARY KEY,
    uuid UUID NOT NULL,
    text VARCHAR(256) NOT NULL
);

-- Предоставление прав на таблицу
GRANT ALL PRIVILEGES ON TABLE messages TO minecraft_user;
GRANT ALL PRIVILEGES ON SEQUENCE messages_id_seq TO minecraft_user;

-- Создание индекса для быстрого поиска по UUID
CREATE INDEX IF NOT EXISTS idx_messages_uuid ON messages(uuid);

-- Создание индекса для быстрого поиска по тексту
CREATE INDEX IF NOT EXISTS idx_messages_text ON messages(text);

-- Проверка создания таблицы
\d messages;
