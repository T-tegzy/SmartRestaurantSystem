package behavioral.strategy;

public class PercentageDiscount implements DiscountStrategy {

    private final int percentage;

    public PercentageDiscount(int percentage) {
        this.percentage = percentage;
    }

    @Override
    public int applyDiscount(int totalAmount) {
        return totalAmount - (totalAmount * percentage / 100);
    }
}
