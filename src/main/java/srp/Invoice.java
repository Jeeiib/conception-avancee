package srp;

/**
 * Une facture : ses données et ce qu'elle sait dire d'elle-même.
 * Elle ne sait ni s'enregistrer ni s'envoyer : ce sont deux autres raisons de changer,
 * confiées à {@link InvoiceFileStorage} et à {@link EmailService}.
 */
public class Invoice {
    private final String customer;
    private final double amount;

    public Invoice(String customer, double amount) {
        this.customer = customer;
        this.amount = amount;
    }

    public String summary() {
        return customer + " owes " + amount;
    }
}
