package UI;

import creational.factory.MenuItemFactory;
import creational.singleton.MenuManager;
import database.DatabaseInitializer;
import javafx.application.Application;
import javafx.stage.Stage;

public class SmartRestaurantApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        
        // Initialize database
        DatabaseInitializer.initialize();
        
        // Load sample menu items
        initializeMenuItems();

        DashboardView dashboard = new DashboardView(primaryStage);

        primaryStage.setTitle("Smart Restaurant System");
        primaryStage.setScene(dashboard.getScene());
        primaryStage.show();
    }
    
    private void initializeMenuItems() {
        MenuManager manager = MenuManager.getInstance();
        
        // Add sample menu items
        manager.addMenuItem(MenuItemFactory.createMenuItem("meal", "Burger Meal", 65));
        manager.addMenuItem(MenuItemFactory.createMenuItem("meal", "Chicken and Chips", 45));
        manager.addMenuItem(MenuItemFactory.createMenuItem("meal", "Hot Dog and Fries", 40));
        manager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Coke", 5));
        manager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Pepsi", 5));
        manager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Fanta", 5));
        manager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Sprite", 5));
        manager.addMenuItem(MenuItemFactory.createMenuItem("drink", "Water", 5));
    }

    public static void main(String[] args) {
        launch();
    }
}

