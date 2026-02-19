package dao;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderDAO {

    public void saveOrder(int total) {

        String sql = "INSERT INTO orders(total) VALUES(?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, total);
            pstmt.executeUpdate();

            System.out.println("Order saved successfully.");

        } catch (Exception e) {
            System.out.println("Order save failed: " + e.getMessage());
        }
    }
}
