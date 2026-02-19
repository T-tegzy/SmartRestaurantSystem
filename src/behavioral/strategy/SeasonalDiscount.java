package behavioral.strategy;

public class SeasonalDiscount implements DiscountStrategy {
    
    @Override
    public int applyDiscount(int totalAmount) {
        // 10% seasonal discount
        return totalAmount - (totalAmount * 10 / 100);
    }
}
