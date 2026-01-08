package it.uniroma3.siw.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Utility per operazioni con date.
 */
public final class DateUtils {

    private static final DateTimeFormatter ITALIAN_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter ISO_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    private DateUtils() {
        // Utility class
    }

    /**
     * Formatta una data in formato italiano (dd/MM/yyyy).
     */
    public static String formatItalian(LocalDate date) {
        return date != null ? date.format(ITALIAN_FORMAT) : "";
    }

    /**
     * Formatta una data in formato ISO (yyyy-MM-dd).
     */
    public static String formatISO(LocalDate date) {
        return date != null ? date.format(ISO_FORMAT) : "";
    }

    /**
     * Calcola i giorni rimanenti fino a una data.
     * 
     * @return giorni restanti, 0 se la data è passata
     */
    public static long daysUntil(LocalDate targetDate) {
        if (targetDate == null)
            return 0;
        long days = ChronoUnit.DAYS.between(LocalDate.now(), targetDate);
        return Math.max(0, days);
    }

    /**
     * Verifica se una data è nel passato.
     */
    public static boolean isPast(LocalDate date) {
        return date != null && date.isBefore(LocalDate.now());
    }

    /**
     * Verifica se una data è nel futuro.
     */
    public static boolean isFuture(LocalDate date) {
        return date != null && date.isAfter(LocalDate.now());
    }

    /**
     * Aggiunge mesi a una data.
     */
    public static LocalDate addMonths(LocalDate date, int months) {
        return date != null ? date.plusMonths(months) : LocalDate.now().plusMonths(months);
    }

    /**
     * Ottiene la data odierna.
     */
    public static LocalDate today() {
        return LocalDate.now();
    }
}
