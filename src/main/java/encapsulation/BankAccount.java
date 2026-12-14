package encapsulation;

public class BankAccount {

  // Le coffre : personne hors de la classe ne peut lire ni écrire ces champs directement.
  private final String owner;
  private double balance;

  public BankAccount(String owner, double balance) {
    this.owner = owner;
    this.balance = balance;
  }

  // Des fenêtres pour regarder, sans pouvoir modifier.
  public String getOwner() {
    return owner;
  }

  public double getBalance() {
    return balance;
  }

  // Le guichetier : chaque opération passe par une vérification.
  public void deposit(double amount) {
    requirePositive(amount);
    balance += amount;
  }

  public void withdraw(double amount) {
    requirePositive(amount);
    balance -= amount;
  }

  private void requirePositive(double amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Le montant doit être positif : " + amount);
    }
  }
}
