package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DatabaseConnection;
import model.Drink;
import model.Meal;
import model.MenuItem;

public class MenuDAO {

    public List<MenuItem> getAllMenuItems() {
        String sql = "SELECT name, price, type FROM menu";
        List<MenuItem> items = new ArrayList<>();

        try (Connection conn = DatabaseConnection.connect();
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

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, price);
            pstmt.setString(3, type);
            pstmt.executeUpdate();

            System.out.println("Menu item saved: " + name);

        } catch (Exception e) {
            System.out.println("Menu save failed: " + e.getMessage());
        }
    }

    public boolean menuItemExists(String name) {
        String sql = "SELECT COUNT(*) FROM menu WHERE name = ?";
        
        try (Connection conn = DatabaseConnection.connect();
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
}
