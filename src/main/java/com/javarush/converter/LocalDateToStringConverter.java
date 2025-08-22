package com.javarush.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Converter
public class LocalDateToStringConverter implements AttributeConverter<LocalDate, String> {

    private static final DateTimeFormatter DB_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yy");
    private static final DateTimeFormatter JAVA_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Преобразует LocalDate в строку для БД: 1990-05-15 → "15.05.90"
     */
    @Override
    public String convertToDatabaseColumn(LocalDate attribute) {
        return attribute != null ? attribute.format(DB_FORMAT) : null;
    }

    /**
     * Преобразует строку из БД в LocalDate: "15.05.90" → LocalDate.of(1990, 5, 15)
     */
    @Override
    public LocalDate convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return null;
        }
        // Дополняем до 2000-х, если год < 50, иначе — 1900-е
        String[] parts = dbData.split("\\.");
        int year = Integer.parseInt(parts[2]);
        year = year < 50 ? 2000 + year : 1900 + year;
        return LocalDate.parse(year + "-" + parts[1] + "-" + parts[0], JAVA_FORMAT);
    }
}