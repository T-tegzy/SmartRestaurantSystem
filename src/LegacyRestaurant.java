import java.util.ArrayList;
import java.util.Scanner;

public class LegacyRestaurant {
    
    private final ArrayList<String> menuItems = new ArrayList<>();
    private final ArrayList<Integer> menuPrices = new ArrayList<>();
    
    public LegacyRestaurant() {
        // Food items and Prices
        menuItems.add("Burger");
        menuPrices.add(50);
        menuItems.add("Pizza");
        menuPrices.add(100);
        menuItems.add("Coke");
        menuPrices.add(20);
    }

    public void showMenu() {
        System.out.println("Menu:");
        for (int i = 0; i < menuItems.size(); i++) {
            System.out.println((i+1) + ". " + menuItems.get(i) + " - £" + menuPrices.get(i));
        }
    }

    public void takeOrder() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> orders = new ArrayList<>();
        ArrayList<Integer> orderPrices = new ArrayList<>();
        
        while (true) {
            System.out.println("Enter menu number to order (0 to finish):");
            int choice = scanner.nextInt();
            if (choice == 0) break;
            if (choice < 1 || choice > menuItems.size()) {
                System.out.println("Invalid choice!");
                continue;
            }
            orders.add(menuItems.get(choice-1));
            orderPrices.add(menuPrices.get(choice-1));
        }
        
        int total = 0;
        for (int price : orderPrices) total += price;
        
        System.out.println("Apply discount? (yes/no):");
        String discount = scanner.next();
        if (discount.equalsIgnoreCase("yes")) {
            total = total - (total / 10); // 10% discount
        }
        
        System.out.println("Order summary:");
        for (String item : orders) System.out.println("- " + item);
        System.out.println("Total price: $" + total);
    }

    public static void main(String[] args) {
        LegacyRestaurant restaurant = new LegacyRestaurant();
        restaurant.showMenu();
        restaurant.takeOrder();
    }
}