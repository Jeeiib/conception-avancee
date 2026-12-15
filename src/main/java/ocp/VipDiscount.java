package ocp;

/** Client VIP : 20 % de remise. */
public class VipDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount * 0.20;
    }
}
