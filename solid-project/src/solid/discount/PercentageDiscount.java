package solid.discount;


public class PercentageDiscount implements DiscountPolicy {

    private double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    public double applyDiscount(double amount) {
        return amount * percent / 100;
    }
}
