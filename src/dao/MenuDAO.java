package dao;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MenuDAO {

    public void saveMenuItem(String name, int price) {

        String sql = "INSERT INTO menu(name, price) VALUES(?, ?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, price);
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
