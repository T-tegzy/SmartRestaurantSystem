package creational.singleton;

import java.util.ArrayList;
import java.util.List;
import model.MenuItem;

public class MenuManager {

    private static MenuManager instance;
    private final List<MenuItem> menuItems;

    private MenuManager() {
        menuItems = new ArrayList<>();
    }

    public static MenuManager getInstance() {
        if (instance == null) {
            instance = new MenuManager();
        }
        return instance;
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public List<MenuItem> getMenuItems() {
        return menuItems;
    }

    public void showMenu() {
        System.out.println("Menu:");
        for (int i = 0; i < menuItems.size(); i++) {
            MenuItem item = menuItems.get(i);
            System.out.println((i + 1) + ". " + item.getName() + " - £" + item.getPrice());
        }
    }
}
