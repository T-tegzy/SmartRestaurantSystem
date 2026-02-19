package model;

import behavioral.observer.OrderObserver;
import behavioral.strategy.DiscountStrategy;
import behavioral.strategy.NoDiscount;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final List<MenuItem> items = new ArrayList<>();
    private DiscountStrategy discountStrategy = new NoDiscount();
    private final List<OrderObserver> observers = new ArrayList<>();

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void applyDiscount(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void clearItems() {
        items.clear();
    }

    public int calculateTotal() {
        int total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return discountStrategy.applyDiscount(total);
    }

    public void showOrder() {
        System.out.println("Order Summary:");
        for (MenuItem item : items) {
            System.out.println("- " + item.getName() + " (£" + item.getPrice() + ")");
        }
        System.out.println("Total after discount: £" + calculateTotal());
        notifyObservers();
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }
}
