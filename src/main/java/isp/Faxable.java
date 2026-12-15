package isp;

/**
 * Un appareil qui sait faxer. Aucun appareil actuel ne le fait, mais la capacité existait dans
 * l'ancien contrat : un futur fax l'implémentera sans rien imposer aux autres appareils.
 */
public interface Faxable {
    String fax(String content);
}
