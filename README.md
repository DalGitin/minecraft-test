# Minecraft Test Mod

Fabric мод для Minecraft 1.21.1, демонстрирующий интеграцию с Protobuf 3 и PostgreSQL через Hibernate JPA.

## 🎯 Функциональность

- **GUI экран** с полем ввода текстового сообщения и кнопкой отправки (клавиша `M`)
- **Protobuf 3** для сериализации сообщений клиент-сервер
- **PostgreSQL** база данных для хранения сообщений
- **Hibernate JPA** для работы с базой данных
- **Локализация** (английский и русский языки)

## 📋 Требования

- **Java 21+**
- **Gradle 8.14**
- **PostgreSQL 12+**
- **Minecraft 1.21.1**
- **Fabric Loader 0.16.9+**

## 🚀 Быстрый старт

### 1. Настройка базы данных

```sql
-- Создание базы данных
CREATE DATABASE minecraft_test;
CREATE USER minecraft_user WITH PASSWORD 'minecraft_password';
GRANT ALL PRIVILEGES ON DATABASE minecraft_test TO minecraft_user;

-- Подключение к базе
\c minecraft_test;

-- Создание таблицы (создается автоматически при первом запуске)
CREATE TABLE IF NOT EXISTS messages (
    id SERIAL PRIMARY KEY,
    uuid UUID NOT NULL,
    text VARCHAR(256) NOT NULL
);

-- Предоставление прав
GRANT ALL PRIVILEGES ON TABLE messages TO minecraft_user;
GRANT ALL PRIVILEGES ON SEQUENCE messages_id_seq TO minecraft_user;
```

### 2. Сборка мода

```bash
./gradlew build
```

### 3. Установка

1. Скопируйте `build/libs/minecraft-test-1.0.0.jar` в папку `mods` сервера/клиента
2. Убедитесь, что установлен Fabric Loader
3. Запустите сервер/клиент

### 4. Использование

1. В игре нажмите клавишу `M` для открытия экрана сообщений
2. Введите текст сообщения (максимум 256 символов)
3. Нажмите Enter или кнопку "Отправить"
4. Сообщение будет отправлено на сервер и сохранено в базу данных

## 🏗️ Архитектура

### Поток данных
```
Игрок нажимает M → GUI экран → Ввод текста → Protobuf сериализация → 
Сетевой пакет → Сервер → Декодирование → Hibernate JPA → PostgreSQL
```

### Компоненты системы

#### Клиентская часть (`src/client/java/`)
- **`MinecraftTestModClient.java`** - главный клиентский класс, регистрация клавиши M
- **`MessageScreen.java`** - GUI экран с полем ввода и кнопками
- **`ClientNetworkHandler.java`** - отправка Protobuf сообщений на сервер

#### Серверная часть (`src/main/java/`)
- **`MinecraftTestMod.java`** - главный класс мода, инициализация
- **`NetworkHandler.java`** - регистрация и обработка сетевых пакетов
- **`MessagePayload.java`** - структура сетевого пакета с Protobuf
- **`MessageHandler.java`** - обработка полученных сообщений

#### Слой данных
- **`DatabaseManager.java`** - управление подключением к PostgreSQL
- **`MessageEntity.java`** - JPA сущность для таблицы messages
- **`MessageRepository.java`** - репозиторий для работы с базой данных

#### Protobuf
- **`message.proto`** - схема Protobuf 3
- **`MessageProtos.java`** - сгенерированные Java классы

## ⚙️ Конфигурация

### Настройка подключения к БД

Отредактируйте `src/main/resources/META-INF/persistence.xml`:

```xml
<property name="jakarta.persistence.jdbc.url" value="jdbc:postgresql://localhost:5432/minecraft_test"/>
<property name="jakarta.persistence.jdbc.user" value="minecraft_user"/>
<property name="jakarta.persistence.jdbc.password" value="minecraft_password"/>
```

### Настройки Hibernate

```xml
<property name="hibernate.dialect" value="org.hibernate.dialect.PostgreSQLDialect"/>
<property name="hibernate.hbm2ddl.auto" value="update"/>
<property name="hibernate.show_sql" value="true"/>
```

## 🗂️ Структура проекта

```
minecraft-test/
├── src/main/java/                    # Серверная часть
│   ├── MinecraftTestMod.java         # Главный класс мода
│   ├── database/                     # Hibernate JPA
│   │   ├── DatabaseManager.java      # Менеджер БД
│   │   ├── MessageEntity.java        # JPA сущность
│   │   └── MessageRepository.java    # Репозиторий
│   └── network/                      # Сетевые пакеты
│       ├── NetworkHandler.java       # Обработчик пакетов
│       ├── MessageHandler.java       # Обработчик сообщений
│       └── MessagePayload.java       # Структура пакета
├── src/client/java/                  # Клиентская часть
│   ├── MinecraftTestModClient.java   # Клиентский класс
│   ├── client/
│   │   └── MessageScreen.java        # GUI экран
│   └── network/
│       └── ClientNetworkHandler.java # Клиентские пакеты
├── src/main/proto/                   # Protobuf схемы
│   └── message.proto
├── src/main/resources/               # Ресурсы
│   ├── fabric.mod.json              # Метаданные мода
│   ├── META-INF/
│   │   └── persistence.xml          # Конфигурация Hibernate
│   └── assets/minecraft-test/lang/  # Локализация
├── database_setup.sql               # SQL скрипт настройки БД
├── test_data.sql                    # Тестовые данные
└── build.gradle                     # Конфигурация сборки
```

## 🛠️ Технологический стек

- **Minecraft 1.21.1** + **Fabric API** - основа мода
- **Java 21** + **Gradle 8.14** - разработка и сборка
- **Protobuf 3** - сериализация сообщений
- **PostgreSQL** - база данных
- **Hibernate JPA** + **HikariCP** - ORM и пул соединений
- **Jakarta Persistence** - JPA API

## 🧪 Тестирование

### Проверка работы мода

1. Подключитесь к серверу с установленным модом
2. Отправьте несколько сообщений через GUI (клавиша M)
3. Проверьте базу данных:

```sql
SELECT * FROM messages ORDER BY id DESC LIMIT 10;
```

### Тестовые данные

Выполните `test_data.sql` для добавления тестовых сообщений:

```sql
INSERT INTO messages (uuid, text) VALUES 
    ('550e8400-e29b-41d4-a716-446655440000', 'Привет, это тестовое сообщение!'),
    ('550e8400-e29b-41d4-a716-446655440001', 'Hello, this is a test message!');
```

## 🔧 Устранение неполадок

### Ошибка подключения к БД
- Проверьте, что PostgreSQL запущен
- Убедитесь в правильности параметров подключения
- Проверьте права пользователя на базу данных

### Мод не загружается
- Убедитесь в совместимости версии Fabric Loader
- Проверьте наличие всех зависимостей
- Посмотрите логи сервера/клиента

### Сообщения не сохраняются
- Проверьте подключение к базе данных
- Убедитесь, что таблица `messages` создана
- Проверьте логи сервера на наличие ошибок

## 📊 Мониторинг

Логи мода можно найти в:
- **Сервер**: `logs/latest.log`
- **Клиент**: `.minecraft/logs/latest.log`

Ищите строки с `[minecraft-test]` для логов мода.

## 📝 Лицензия

MIT License

---

**Готово к использованию!** 🎮 Проект полностью функционален и готов к установке.