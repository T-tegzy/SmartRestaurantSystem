package creational.factory;

import model.*;

public class MenuItemFactory {

    public static MenuItem createMenuItem(String type, String name, int price) {

        if (type.equalsIgnoreCase("meal")) {
            return new Meal(name, price);
        } 
        else if (type.equalsIgnoreCase("drink")) {
            return new Drink(name, price);
        } 
        else {
            throw new IllegalArgumentException("Unknown menu item type");
        }
    }
}
