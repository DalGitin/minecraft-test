-- Тестовые данные для Minecraft Test Mod
-- Выполните этот скрипт после настройки базы данных для тестирования

-- Подключение к базе данных
\c minecraft_test;

-- Вставка тестовых сообщений
INSERT INTO messages (uuid, text) VALUES 
    ('550e8400-e29b-41d4-a716-446655440000', 'Привет, это тестовое сообщение!'),
    ('550e8400-e29b-41d4-a716-446655440001', 'Hello, this is a test message!'),
    ('550e8400-e29b-41d4-a716-446655440002', 'Тест работы с кириллицей'),
    ('550e8400-e29b-41d4-a716-446655440003', 'Test with special characters: !@#$%^&*()'),
    ('550e8400-e29b-41d4-a716-446655440004', 'Очень длинное сообщение для тестирования ограничения в 256 символов. Это сообщение должно быть сохранено в базе данных без проблем, так как оно не превышает максимальную длину поля text. Давайте проверим, как работает наша система с длинными сообщениями.');

-- Проверка вставленных данных
SELECT 
    id,
    uuid,
    text,
    LENGTH(text) as text_length
FROM messages 
ORDER BY id DESC;

-- Статистика по сообщениям
SELECT 
    COUNT(*) as total_messages,
    COUNT(DISTINCT uuid) as unique_players,
    AVG(LENGTH(text)) as avg_message_length,
    MAX(LENGTH(text)) as max_message_length
FROM messages;
