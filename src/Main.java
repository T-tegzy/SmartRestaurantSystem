public class Main {

    public static void main(String[] args) {

        MenuManager menuManager = MenuManager.getInstance();

        CompositeMeal burgerMeal = new CompositeMeal("Burger Meal");
        burgerMeal.add(new Ingredient("Burger Patty", 40));
        burgerMeal.add(new Ingredient("Bun", 10));
        burgerMeal.add(new Ingredient("Cheese", 15));

        CompositeMeal chickenAndChipsMeal = new CompositeMeal("Chicken and Chips");
        chickenAndChipsMeal.add(new Ingredient("Chicken", 30));
        chickenAndChipsMeal.add(new Ingredient("chips", 10));
        chickenAndChipsMeal.add(new Ingredient("Ketchup", 5));
        
        CompositeMeal hotDogAndFriesMeal = new CompositeMeal("Hot Dog and Fries");
        hotDogAndFriesMeal.add(new Ingredient("Hot Dog", 25));
        hotDogAndFriesMeal.add(new Ingredient("Fries", 10));
        hotDogAndFriesMeal.add(new Ingredient("Ketchup", 5));

        menuManager.addMenuItem(new Meal(burgerMeal.getName(), burgerMeal.getPrice()));
        menuManager.addMenuItem(new Meal(chickenAndChipsMeal.getName(), chickenAndChipsMeal.getPrice()));
        menuManager.addMenuItem(new Meal(hotDogAndFriesMeal.getName(), hotDogAndFriesMeal.getPrice()));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Coke", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Pepsi", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Fanta", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Sprite", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Water", 5));

        menuManager.showMenu();

        OrderFacade orderFacade = new OrderFacade();
        Order order = orderFacade.placeOrder(new int[]{1, 2});

        order.showOrder();
    }
}
