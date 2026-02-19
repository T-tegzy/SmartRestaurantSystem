import behavioral.command.*;
import behavioral.observer.*;
import behavioral.strategy.*;
import creational.factory.MenuItemFactory;
import creational.singleton.MenuManager;
import database.DatabaseConnection;
import database.DatabaseInitializer;
import java.util.ArrayList;
import java.util.Scanner;
import model.*;
import structural.composite.*;
import structural.facade.OrderFacade;

public class Main {
    public static void main(String[] args) {

        DatabaseInitializer.initialize();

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

        // Add to in-memory menu
        menuManager.addMenuItem(new Meal(burgerMeal.getName(), burgerMeal.getPrice()));
        menuManager.addMenuItem(new Meal(chickenAndChipsMeal.getName(), chickenAndChipsMeal.getPrice()));
        menuManager.addMenuItem(new Meal(hotDogAndFriesMeal.getName(), hotDogAndFriesMeal.getPrice()));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Coke", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Pepsi", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Fanta", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Sprite", 5));
        menuManager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Water", 5));

        // Save to database if not already exists
        if (!DatabaseConnection.menuItemExists("Burger Meal")) {
            DatabaseConnection.insertMenuItem("Burger Meal", 65);
            DatabaseConnection.insertMenuItem("Chicken and Chips", 45);
            DatabaseConnection.insertMenuItem("Hot Dog and Fries", 40);
            DatabaseConnection.insertMenuItem("Coke", 5);
            DatabaseConnection.insertMenuItem("Pepsi", 5);
            DatabaseConnection.insertMenuItem("Fanta", 5);
            DatabaseConnection.insertMenuItem("Sprite", 5);
            DatabaseConnection.insertMenuItem("Water", 5);
        }

        menuManager.showMenu();

        try (Scanner scanner = new Scanner(System.in)) {
            ArrayList<Integer> selectedItems = new ArrayList<>();
            
            System.out.println("\nEnter menu numbers to order (0 to finish):");
            while (true) {
                int choice = scanner.nextInt();
                if (choice == 0) break;
                if (choice < 1 || choice > menuManager.getMenuItems().size()) {
                    System.out.println("Invalid choice! Try again.");
                    continue;
                }
                selectedItems.add(choice);
                System.out.println("Added item " + choice + ". Enter another (0 to finish):");
            }
            
            int[] orderArray = selectedItems.stream().mapToInt(i -> i).toArray();

            
            
            OrderFacade orderFacade = new OrderFacade();
            Order order = orderFacade.placeOrder(orderArray);

            order.addObserver(new KitchenDisplay());
            order.addObserver(new BillingSystem());

            OrderInvoker invoker = new OrderInvoker();

            // Ask if user wants discount
            System.out.println("\nApply discount? (yes/no):");
            String discountResponse = scanner.next();
            
            OrderCommand discountCommand;
            if (discountResponse.equalsIgnoreCase("yes")) {
                discountCommand = new ApplyDiscountCommand(order, new SeasonalDiscount());
            } else {
                discountCommand = new ApplyDiscountCommand(order, new NoDiscount());
            }
            
            invoker.executeCommand(discountCommand);

            // Ask if user wants to cancel the order
            System.out.println("\nDo you want to cancel this order? (yes/no):");
            String response = scanner.next();
            
            if (response.equalsIgnoreCase("yes")) {
                OrderCommand cancelCommand = new CancelOrderCommand();
                invoker.executeCommand(cancelCommand);
            } else {
                System.out.println("Order confirmed!");
                order.showOrder();
                DatabaseConnection.insertOrder(order.calculateTotal());
            }
        }
    }
}
