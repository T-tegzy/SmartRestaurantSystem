package behavioral.strategy;

public class NoDiscount implements DiscountStrategy {
    
    @Override
    public int applyDiscount(int totalAmount) {
        return totalAmount;
    }
}
