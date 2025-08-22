package com.javarush.util;

import lombok.Getter;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {
    @Getter
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        // Создаём реестр без .configure() — Hibernate сам найдёт hibernate.properties
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .build();// ← подхватывает hibernate.properties автоматически

        try {
            MetadataSources metadataSources = new MetadataSources(registry);
            metadataSources.addAnnotatedClass(com.javarush.entity.User.class);
            metadataSources.addAnnotatedClass(com.javarush.entity.Profile.class);
            metadataSources.addAnnotatedClass(com.javarush.entity.Post.class);
            metadataSources.addAnnotatedClass(com.javarush.entity.UserPreference.class);
            metadataSources.addAnnotatedClass(com.javarush.entity.Address.class);
            return metadataSources.buildMetadata().buildSessionFactory();

        } catch (Exception e) {
            System.err.println("Ошибка создания SessionFactory: " + e);
            e.printStackTrace();
            StandardServiceRegistryBuilder.destroy(registry);
            throw new ExceptionInInitializerError(e);
        }
    }
    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}