package ocp;

/**
 * Une règle de remise. Ajouter un type de client, c'est ajouter une implémentation :
 * on étend le système sans modifier le code existant.
 */
public interface DiscountPolicy {
    /** Renvoie le montant de la remise accordée sur {@code amount}. */
    double apply(double amount);
}
