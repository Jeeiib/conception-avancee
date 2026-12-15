package srp;

import java.io.PrintStream;

/**
 * Envoie une facture par e-mail. Seule raison de changer : la façon de communiquer.
 * L'envoi est simulé par une écriture sur un flux, injecté pour pouvoir le remplacer.
 */
public class EmailService {
    private final PrintStream out;

    public EmailService(PrintStream out) {
        this.out = out;
    }

    public void send(Invoice invoice, String to) {
        out.println("Email to " + to + ": " + invoice.summary());
    }
}
