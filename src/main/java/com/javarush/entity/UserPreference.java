package com.javarush.entity;

import com.javarush.enums.Theme;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

/**
 * Сущность для хранения пользовательских настроек.
 * Демонстрирует:
 * - маппинг enum
 * - хранение JSON (metadata)
 */
@Entity
@Table(name = "user_preferences")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    /**
     * Тема интерфейса: LIGHT, DARK, AUTO
     * Сохраняется как строка в БД (рекомендуемый способ)
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "theme", length = 20)
    private Theme theme;

    @Column(name = "language", length = 10)
    private String language;

    /**
     * Произвольные настройки в формате JSON
     * Пример: {"notifications": {"email": true, "push": false}, "timezone": "Europe/Moscow"}
     *
     * Используем @JdbcTypeCode(SqlTypes.JSON) — работает "из коробки" в Hibernate 6.2+
     * НЕ требует @Convert, если используется Map<String, Object> и есть Jackson
     * !!! Не забудьте добавить его себе в pom.xml
     */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private Map<String, Object> metadata;
}