package it.uniroma3.siw.constants;

/**
 * Classe di costanti per l'applicazione GymManager.
 * Centralizza tutti i valori configurabili per una facile manutenzione.
 */
public final class AppConstants {

    private AppConstants() {
        // Classe utility - non istanziabile
    }

    // ==================== RUOLI ====================
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_DEFAULT = "DEFAULT";

    // ==================== OAUTH PROVIDERS ====================
    public static final String OAUTH_LOCAL = "LOCAL";
    public static final String OAUTH_GOOGLE = "GOOGLE";

    // ==================== LIVELLI CORSO ====================
    public static final String LIVELLO_PRINCIPIANTE = "PRINCIPIANTE";
    public static final String LIVELLO_INTERMEDIO = "INTERMEDIO";
    public static final String LIVELLO_AVANZATO = "AVANZATO";

    // ==================== OBIETTIVI SCHEDA ====================
    public static final String OBIETTIVO_MASSA = "MASSA";
    public static final String OBIETTIVO_DEFINIZIONE = "DEFINIZIONE";
    public static final String OBIETTIVO_FORZA = "FORZA";
    public static final String OBIETTIVO_DIMAGRIMENTO = "DIMAGRIMENTO";
    public static final String OBIETTIVO_TONIFICAZIONE = "TONIFICAZIONE";
    public static final String OBIETTIVO_MANTENIMENTO = "MANTENIMENTO";

    // ==================== GRUPPI MUSCOLARI ====================
    public static final String GRUPPO_PETTO = "PETTO";
    public static final String GRUPPO_SCHIENA = "SCHIENA";
    public static final String GRUPPO_GAMBE = "GAMBE";
    public static final String GRUPPO_SPALLE = "SPALLE";
    public static final String GRUPPO_BRACCIA = "BRACCIA";
    public static final String GRUPPO_ADDOME = "ADDOME";
    public static final String GRUPPO_CARDIO = "CARDIO";

    // ==================== GIORNI SETTIMANA ====================
    public static final String GIORNO_LUNEDI = "LUNEDI";
    public static final String GIORNO_MARTEDI = "MARTEDI";
    public static final String GIORNO_MERCOLEDI = "MERCOLEDI";
    public static final String GIORNO_GIOVEDI = "GIOVEDI";
    public static final String GIORNO_VENERDI = "VENERDI";
    public static final String GIORNO_SABATO = "SABATO";
    public static final String GIORNO_DOMENICA = "DOMENICA";

    // ==================== DURATA ABBONAMENTI (mesi) ====================
    public static final int ABBONAMENTO_MENSILE = 1;
    public static final int ABBONAMENTO_TRIMESTRALE = 3;
    public static final int ABBONAMENTO_SEMESTRALE = 6;
    public static final int ABBONAMENTO_ANNUALE = 12;

    // ==================== MESSAGGI ====================
    public static final String MSG_REGISTRAZIONE_OK = "Registrazione completata con successo!";
    public static final String MSG_USERNAME_EXISTS = "Username già in uso";
    public static final String MSG_LOGIN_ERROR = "Username o password non validi";
    public static final String MSG_ACCESS_DENIED = "Non hai i permessi per accedere a questa risorsa";

    // ==================== REDIRECT URLS ====================
    public static final String REDIRECT_HOME = "redirect:/";
    public static final String REDIRECT_LOGIN = "redirect:/login";
    public static final String REDIRECT_LOGIN_SUCCESS = "redirect:/login?success";
    public static final String REDIRECT_ADMIN_MEMBRI = "redirect:/admin/membri";
    public static final String REDIRECT_ADMIN_CORSI = "redirect:/admin/corsi";

    // ==================== VIEW NAMES ====================
    public static final String VIEW_INDEX = "index";
    public static final String VIEW_LOGIN = "login";
    public static final String VIEW_REGISTER = "auth/register";
    public static final String VIEW_CORSI = "corsi";
    public static final String VIEW_CORSO_DETAIL = "corso-detail";
}
