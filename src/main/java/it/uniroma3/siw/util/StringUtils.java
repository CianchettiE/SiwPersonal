package it.uniroma3.siw.util;

/**
 * Utility per validazione stringhe e input.
 */
public final class StringUtils {

    private StringUtils() {
        // Utility class
    }

    /**
     * Verifica se una stringa è null o vuota.
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Verifica se una stringa non è null e non vuota.
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * Ritorna una stringa di default se quella fornita è vuota.
     */
    public static String defaultIfEmpty(String str, String defaultValue) {
        return isEmpty(str) ? defaultValue : str;
    }

    /**
     * Tronca una stringa alla lunghezza massima specificata.
     */
    public static String truncate(String str, int maxLength) {
        if (str == null)
            return "";
        if (str.length() <= maxLength)
            return str;
        return str.substring(0, maxLength) + "...";
    }

    /**
     * Capitalizza la prima lettera di una stringa.
     */
    public static String capitalize(String str) {
        if (isEmpty(str))
            return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    /**
     * Genera le iniziali da un nome completo.
     */
    public static String getInitials(String fullName) {
        if (isEmpty(fullName))
            return "";
        StringBuilder initials = new StringBuilder();
        for (String part : fullName.split("\\s+")) {
            if (!part.isEmpty()) {
                initials.append(part.charAt(0));
            }
        }
        return initials.toString().toUpperCase();
    }

    /**
     * Valida un'email con regex base.
     */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email))
            return false;
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
