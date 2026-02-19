package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class CompositeMeal extends MenuComponent {

    private final String name;
    private final List<MenuComponent> components = new ArrayList<>();

    public CompositeMeal(String name) {
        this.name = name;
    }

    @Override
    public void add(MenuComponent component) {
        components.add(component);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPrice() {
        int total = 0;
        for (MenuComponent component : components) {
            total += component.getPrice();
        }
        return total;
    }
}
