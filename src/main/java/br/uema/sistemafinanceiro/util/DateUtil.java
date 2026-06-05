package br.uema.sistemafinanceiro.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtil {
    private static final DateTimeFormatter DB_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter BR_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private DateUtil() {
    }

    public static String today() {
        return LocalDate.now().format(DB_FORMAT);
    }

    public static String toDatabase(LocalDate date) {
        return date == null ? "" : date.format(DB_FORMAT);
    }

    public static LocalDate fromDatabase(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(value, DB_FORMAT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static String toBrazilian(String value) {
        LocalDate date = fromDatabase(value);
        return date == null ? "" : date.format(BR_FORMAT);
    }
}
