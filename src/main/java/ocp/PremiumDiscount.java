package ocp;

/** Client premium : 10 % de remise. */
public class PremiumDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount * 0.10;
    }
}
