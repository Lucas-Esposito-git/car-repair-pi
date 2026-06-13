package com.mycompany.car.repair.pi.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class DateUtils {
    private static final DateTimeFormatter API_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE; // yyyy-MM-dd
    private static final DateTimeFormatter VIEW_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private DateUtils() {}

    public static String apiToView(String value) {
        if (value == null || value.isBlank()) return "";
        try {
            return LocalDate.parse(value, API_FORMAT).format(VIEW_FORMAT);
        } catch (DateTimeParseException ex) {
            return value;
        }
    }

    public static String viewToApi(String value) {
        if (value == null || value.isBlank()) return null;
        String text = value.trim();
        try {
            return LocalDate.parse(text, VIEW_FORMAT).format(API_FORMAT);
        } catch (DateTimeParseException ignored) {
            try {
                return LocalDate.parse(text, API_FORMAT).format(API_FORMAT);
            } catch (DateTimeParseException ex) {
                throw new IllegalArgumentException("Data inválida. Use o formato dd-MM-yyyy. Exemplo: 28-02-2026");
            }
        }
    }
}
