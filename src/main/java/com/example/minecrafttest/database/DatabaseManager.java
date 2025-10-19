package com.example.minecrafttest.database;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DatabaseManager {
    private EntityManagerFactory entityManagerFactory;
    private MessageRepository messageRepository;

    public void initialize() {
        // Database configuration
        Map<String, String> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.driver", "org.postgresql.Driver");
        properties.put("jakarta.persistence.jdbc.url", "jdbc:postgresql://localhost:5432/minecraft_test");
        properties.put("jakarta.persistence.jdbc.user", "minecraft_user");
        properties.put("jakarta.persistence.jdbc.password", "minecraft_password");
        
        // Hibernate specific properties
        properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        properties.put("hibernate.hbm2ddl.auto", "update");
        properties.put("hibernate.show_sql", "true");
        properties.put("hibernate.format_sql", "true");
        properties.put("hibernate.connection.pool_size", "10");
        properties.put("hibernate.connection.provider_class", "com.zaxxer.hikari.hibernate.HikariConnectionProvider");
        
        // HikariCP specific properties
        properties.put("hibernate.hikari.connectionTimeout", "20000");
        properties.put("hibernate.hikari.minimumIdle", "5");
        properties.put("hibernate.hikari.maximumPoolSize", "20");
        properties.put("hibernate.hikari.idleTimeout", "300000");
        properties.put("hibernate.hikari.maxLifetime", "1200000");

        try {
            entityManagerFactory = Persistence.createEntityManagerFactory("minecraft-test-pu", properties);
            messageRepository = new MessageRepository(entityManagerFactory);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database", e);
        }
    }

    public MessageRepository getMessageRepository() {
        if (messageRepository == null) {
            throw new IllegalStateException("Database not initialized");
        }
        return messageRepository;
    }

    public void close() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }
}
