package behavioral.command;

import behavioral.strategy.DiscountStrategy;
import behavioral.strategy.NoDiscount;
import model.Order;

public class ApplyDiscountCommand implements OrderCommand {

    private final Order order;
    private final DiscountStrategy discountStrategy;

    public ApplyDiscountCommand(Order order, DiscountStrategy discountStrategy) {
        this.order = order;
        this.discountStrategy = discountStrategy;
    }

    @Override
    public void execute() {
        order.setDiscountStrategy(discountStrategy);
        if (!(discountStrategy instanceof NoDiscount)) {
            System.out.println("Discount applied successfully.");
        }
    }
}
