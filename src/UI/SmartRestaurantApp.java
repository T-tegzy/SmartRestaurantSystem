package UI;

import java.util.List;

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

        List<MenuItem> itemsFromDB = dao.getAllMenuItems();

        if (itemsFromDB.isEmpty()) {
            dao.insertMeal(new Meal("Burger Meal", 65));
            dao.insertMeal(new Meal("Chicken and Chips", 45));
            dao.insertDrink(new Drink("Coke", 5));
            dao.insertDrink(new Drink("Pepsi", 5));
            dao.insertDrink(new Drink("Fanta", 5));
            dao.insertDrink(new Drink("Sprite", 5));
            dao.insertDrink(new Drink("Water", 5));

            itemsFromDB = dao.getAllMenuItems();
        }

        for (MenuItem item : itemsFromDB) {
            manager.addMenuItem(item);
        }
    }

    public static void main(String[] args) {
        launch();
    }
}

