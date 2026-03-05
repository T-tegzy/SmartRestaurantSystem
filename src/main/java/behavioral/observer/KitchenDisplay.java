package behavioral.observer;

import model.Order;

public class KitchenDisplay implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("Kitchen notified: Start preparing order.");
    }
}
