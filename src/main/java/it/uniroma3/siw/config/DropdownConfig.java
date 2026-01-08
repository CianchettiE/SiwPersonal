package it.uniroma3.siw.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import it.uniroma3.siw.constants.AppConstants;

/**
 * Configurazione centralizzata per liste dropdown e opzioni UI.
 * Iniettabile nei controller per popolare i form.
 */
@Component
public class DropdownConfig {

    /**
     * Lista dei livelli disponibili per i corsi.
     */
    public List<String> getLivelli() {
        return Arrays.asList(
                AppConstants.LIVELLO_PRINCIPIANTE,
                AppConstants.LIVELLO_INTERMEDIO,
                AppConstants.LIVELLO_AVANZATO);
    }

    /**
     * Lista degli obiettivi per le schede di allenamento.
     */
    public List<String> getObiettivi() {
        return Arrays.asList(
                AppConstants.OBIETTIVO_MASSA,
                AppConstants.OBIETTIVO_DEFINIZIONE,
                AppConstants.OBIETTIVO_FORZA,
                AppConstants.OBIETTIVO_DIMAGRIMENTO,
                AppConstants.OBIETTIVO_TONIFICAZIONE,
                AppConstants.OBIETTIVO_MANTENIMENTO);
    }

    /**
     * Lista dei gruppi muscolari.
     */
    public List<String> getGruppiMuscolari() {
        return Arrays.asList(
                AppConstants.GRUPPO_PETTO,
                AppConstants.GRUPPO_SCHIENA,
                AppConstants.GRUPPO_GAMBE,
                AppConstants.GRUPPO_SPALLE,
                AppConstants.GRUPPO_BRACCIA,
                AppConstants.GRUPPO_ADDOME,
                AppConstants.GRUPPO_CARDIO);
    }

    /**
     * Lista dei giorni della settimana.
     */
    public List<String> getGiorniSettimana() {
        return Arrays.asList(
                AppConstants.GIORNO_LUNEDI,
                AppConstants.GIORNO_MARTEDI,
                AppConstants.GIORNO_MERCOLEDI,
                AppConstants.GIORNO_GIOVEDI,
                AppConstants.GIORNO_VENERDI,
                AppConstants.GIORNO_SABATO,
                AppConstants.GIORNO_DOMENICA);
    }

    /**
     * Opzioni durata abbonamento (mesi).
     */
    public List<Integer> getDurateAbbonamento() {
        return Arrays.asList(
                AppConstants.ABBONAMENTO_MENSILE,
                AppConstants.ABBONAMENTO_TRIMESTRALE,
                AppConstants.ABBONAMENTO_SEMESTRALE,
                AppConstants.ABBONAMENTO_ANNUALE);
    }
}
