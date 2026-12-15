package ocp;

import java.util.Objects;

/**
 * Calcule une remise sans connaître les types de clients : il délègue à la règle reçue.
 * Un nouveau type de client ne demande donc aucune modification de cette classe.
 */
public class DiscountCalculator {

    public double computeDiscount(DiscountPolicy policy, double amount) {
        Objects.requireNonNull(policy, "La règle de remise est obligatoire (StandardDiscount pour aucune remise)");
        return policy.apply(amount);
    }
}
