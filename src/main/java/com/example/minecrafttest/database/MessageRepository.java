package com.example.minecrafttest.database;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.UUID;

public class MessageRepository {
    private final EntityManagerFactory entityManagerFactory;

    public MessageRepository(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
    }

    public void save(MessageEntity message) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(message);
            entityManager.getTransaction().commit();
        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            throw e;
        } finally {
            entityManager.close();
        }
    }

    public List<MessageEntity> findByUuid(UUID uuid) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            TypedQuery<MessageEntity> query = entityManager.createQuery(
                    "SELECT m FROM MessageEntity m WHERE m.uuid = :uuid ORDER BY m.id DESC",
                    MessageEntity.class
            );
            query.setParameter("uuid", uuid);
            return query.getResultList();
        } finally {
            entityManager.close();
        }
    }

    public List<MessageEntity> findAll() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            TypedQuery<MessageEntity> query = entityManager.createQuery(
                    "SELECT m FROM MessageEntity m ORDER BY m.id DESC",
                    MessageEntity.class
            );
            return query.getResultList();
        } finally {
            entityManager.close();
        }
    }
}
