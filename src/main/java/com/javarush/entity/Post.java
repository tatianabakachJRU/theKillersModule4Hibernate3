package com.javarush.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String title;

    @Column(name = "content", length = 2000)
    private String content;

    //@CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    //@UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    @Column(name = "is_public", nullable = false)
    private Boolean isPublic = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    /**
     * Вызывается перед INSERT
     * Устанавливает даты и валидирует поля
     */
    @PrePersist
    private void onCreate() {
        System.out.println("🔧 @PrePersist: Подготовка к созданию поста...");
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        validate();
    }

    /**
     * Вызывается перед UPDATE
     * Обновляет время и проверяет данные
     */
    @PreUpdate
    private void onUpdate() {
        System.out.println("🔄 @PreUpdate: Подготовка к обновлению поста...");
        this.updatedAt = LocalDateTime.now();
        validate();
    }

    /**
     * Вызывается после загрузки из БД
     * Можно использовать для логирования или инициализации
     */
    @PostLoad
    private void onLoad() {
        System.out.printf("@PostLoad: Пост загружен: '%s' (ID: %d)%n", this.title, this.id);
    }

    /**
     * Простая валидация
     */
    private void validate() {
        if (this.title == null || this.title.isBlank()) {
            throw new IllegalStateException("Заголовок поста не может быть пустым!");
        }
        if (this.title.length() > 200) {
            System.out.println("⚠Заголовок слишком длинный — обрезаем до 200 символов.");
            this.title = this.title.substring(0, 200);
        }
        if (this.content == null) {
            this.content = "";
        }
    }
}