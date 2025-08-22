package com.javarush.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Integer id;

    @Column(name = "birth_date", nullable = false)
    //@Convert(converter = LocalDateToStringConverter.class)
    private LocalDate birthDate;

    @Column(name = "bio", length = 2000)
    private String bio;

    @Column(name = "create_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "height", precision = 5, scale = 2)
    private BigDecimal height;

    @Column(name = "avatar")
    private byte[] avatar;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    // Это SQL-выражение, специфичное для PostgreSQL
    // EXTRACT(YEAR FROM AGE(...)) даёт полное количество лет, прошедших с даты рождения — то есть возраст в годах.
    @Formula("EXTRACT(YEAR FROM AGE(birth_date))")
    private Integer age;

    @Embedded
    private Address address;
}