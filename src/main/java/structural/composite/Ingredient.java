package structural.composite;

public class Ingredient extends MenuComponent {

    private final String name;
    private final int price;

    public Ingredient(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPrice() {
        return price;
    }
}
