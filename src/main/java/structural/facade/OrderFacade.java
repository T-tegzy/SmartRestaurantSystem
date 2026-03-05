package structural.facade;

import creational.singleton.MenuManager;
import model.Meal;
import model.MenuItem;
import model.Order;

public class OrderFacade {

    private final MenuManager menuManager;

    public OrderFacade() {
        this.menuManager = MenuManager.getInstance();
    }

    public Order placeOrder(int[] itemIndexes) {

        Order order = new Order();

        for (int index : itemIndexes) {
            MenuItem item = menuManager.getMenuItems().get(index - 1);
            order.addItem(item);
        }

        return order;
    }

    public Order placeOrderFromMeals(java.util.List<Meal> meals) {
        Order order = new Order();
        for (Meal meal : meals) {
            order.addItem(meal);
        }
        return order;
    }
}
