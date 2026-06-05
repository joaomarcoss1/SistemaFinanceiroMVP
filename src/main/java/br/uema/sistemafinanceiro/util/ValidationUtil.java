package br.uema.sistemafinanceiro.util;

import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Locale;

public class ValidationUtil {
    private ValidationUtil() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isPositiveMoney(String value) {
        Double parsed = parseMoney(value);
        return parsed != null && parsed >= 0;
    }

    public static Double parseMoney(String value) {
        if (isBlank(value)) {
            return null;
        }
        String normalized = value.trim().replace("R$", "").replace(" ", "");
        if (normalized.contains(",")) {
            normalized = normalized.replace(".", "").replace(",", ".");
        }
        try {
            return Double.parseDouble(normalized);
        } catch (NumberFormatException e) {
            NumberFormat format = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
            ParsePosition position = new ParsePosition(0);
            Number number = format.parse(value.trim(), position);
            if (number != null && position.getIndex() == value.trim().length()) {
                return number.doubleValue();
            }
            return null;
        }
    }
}
