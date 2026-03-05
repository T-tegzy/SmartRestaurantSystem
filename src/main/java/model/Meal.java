package model;

public class Meal extends MenuItem {

    public Meal(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " - £" + price;
    }
}
