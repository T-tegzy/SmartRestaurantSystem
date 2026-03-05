package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import database.DatabaseConnection;
import model.Drink;
import model.Meal;
import model.MenuItem;

public class MenuDAO {

    private Supplier<Connection> connectionSupplier;

    // use standard Database Connection by default
    public MenuDAO() {
        this.connectionSupplier = DatabaseConnection::connect;
    }

    // use H2 for testing
    public MenuDAO(Supplier<Connection> connectionSupplier) {
        this.connectionSupplier = connectionSupplier;
    }

    public List<MenuItem> getAllMenuItems() {
        String sql = "SELECT name, price, type FROM menu";
        List<MenuItem> items = new ArrayList<>();

        try (Connection conn = connectionSupplier.get();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String type = rs.getString("type");
                String name = rs.getString("name");
                int price = rs.getInt("price");

                if ("drink".equalsIgnoreCase(type)) {
                    items.add(new Drink(name, price));
                } else {
                    items.add(new Meal(name, price));
                }
            }
        } catch (Exception e) {
            System.out.println("Fetch menu failed: " + e.getMessage());
        }

        return items;
    }

    public void insertMeal(Meal meal) {
        saveMenuItem(meal.getName(), meal.getPrice(), "meal");
    }

    public void insertDrink(Drink drink) {
        saveMenuItem(drink.getName(), drink.getPrice(), "drink");
    }

    public void saveMenuItem(String name, int price, String type) {
        String sql = "INSERT INTO menu(name, price, type) VALUES(?, ?, ?)";

        try (Connection conn = connectionSupplier.get();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, price);
            pstmt.setString(3, type);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Menu item saved: " + name);
            } else {
                System.out.println("Menu item already exists: " + name);
            }

        } catch (Exception e) {
            System.out.println("Menu save failed: " + e.getMessage());
        }
    }

    public boolean menuItemExists(String name) {
        String sql = "SELECT COUNT(*) FROM menu WHERE name = ?";
        
        try (Connection conn = connectionSupplier.get();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            System.out.println("Check menu item failed: " + e.getMessage());
        }
        return false;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS menu (" +
                     "name VARCHAR(255) PRIMARY KEY," +
                     "price INT," +
                     "type VARCHAR(50))";

        try (Connection conn = connectionSupplier.get();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (Exception e) {
            System.out.println("Create table failed: " + e.getMessage());
        }
    }
}