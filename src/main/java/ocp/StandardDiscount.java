package ocp;

/** Client standard : aucune remise. C'est aussi la règle par défaut pour un client sans statut. */
public class StandardDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return 0.0;
    }
}
