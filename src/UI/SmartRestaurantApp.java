package UI;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

import creational.singleton.MenuManager;
import dao.MenuDAO;
import database.DatabaseInitializer;
import javafx.application.Application;
import javafx.stage.Stage;
import model.Drink;
import model.Meal;
import model.MenuItem;

public class SmartRestaurantApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        
        // Initialize database
        DatabaseInitializer.initialize();
        
        // Load menu items from database
        initializeMenuItems();

        DashboardView dashboard = new DashboardView(primaryStage);

        primaryStage.setTitle("Smart Restaurant System");
        primaryStage.setScene(dashboard.getScene());
        primaryStage.show();
    }
    
    private void initializeMenuItems() {
        MenuDAO dao = new MenuDAO();
        MenuManager manager = MenuManager.getInstance();
        Set<String> defaultMenuNames = Set.of(
            "Burger Meal",
            "Hot Dog and Fries",
            "Chicken and Chips",
            "Coke",
            "Pepsi",
            "Fanta",
            "Sprite",
            "Water"
        );

        // Keep in-memory menu clean when app is reopened
        manager.getMenuItems().clear();

        // Ensure defaults exist in DB without re-inserting duplicates
        if (!dao.menuItemExists("Burger Meal")) {
            dao.insertMeal(new Meal("Burger Meal", 65));
        }
        if (!dao.menuItemExists("Hot Dog and Fries")) {
            dao.insertMeal(new Meal("Hot Dog and Fries", 40));
        }
        if (!dao.menuItemExists("Chicken and Chips")) {
            dao.insertMeal(new Meal("Chicken and Chips", 45));
        }
        if (!dao.menuItemExists("Coke")) {
            dao.insertDrink(new Drink("Coke", 5));
        }
        if (!dao.menuItemExists("Pepsi")) {
            dao.insertDrink(new Drink("Pepsi", 5));
        }
        if (!dao.menuItemExists("Fanta")) {
            dao.insertDrink(new Drink("Fanta", 5));
        }
        if (!dao.menuItemExists("Sprite")) {
            dao.insertDrink(new Drink("Sprite", 5));
        }
        if (!dao.menuItemExists("Water")) {
            dao.insertDrink(new Drink("Water", 5));
        }

        List<MenuItem> itemsFromDB = dao.getAllMenuItems();

        // Show only default menu items once (prevents growth from test/old DB data)
        LinkedHashMap<String, MenuItem> uniqueDefaults = new LinkedHashMap<>();
        for (MenuItem item : itemsFromDB) {
            if (defaultMenuNames.contains(item.getName()) && !uniqueDefaults.containsKey(item.getName())) {
                uniqueDefaults.put(item.getName(), item);
            }
        }

        for (MenuItem item : uniqueDefaults.values()) {
            manager.addMenuItem(item);
        }
    }

    public static void main(String[] args) {
        launch();
    }
}

