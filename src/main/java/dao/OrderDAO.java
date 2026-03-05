package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DatabaseConnection;
import model.Order;

public class OrderDAO {

    public void saveOrder(Order order) {

        String sql = "INSERT INTO orders(summary, total) VALUES(?, ?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, order.getOrderSummary());
            pstmt.setInt(2, order.getTotal());
            pstmt.executeUpdate();

            System.out.println("Order saved successfully.");

        } catch (Exception e) {
            System.out.println("Order save failed: " + e.getMessage());
        }
    }

    public List<String> getAllOrders() {
        String sql = "SELECT id, summary, total, created_at FROM orders ORDER BY created_at DESC";
        List<String> orders = new ArrayList<>();

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String summary = rs.getString("summary");
                int total = rs.getInt("total");
                String createdAt = rs.getString("created_at");

                // Format summary by replacing newlines with spaces
                String formattedSummary = summary != null ? summary.replace("\n", " ") : "No items";

                String orderText = String.format(
                    "Order #%d | Total: £%d | Items: %s | Time: %s",
                    id, total, formattedSummary, createdAt != null ? createdAt : "N/A"
                );
                orders.add(orderText);
                System.out.println("Loaded order: " + orderText);
            }
            System.out.println("Total orders fetched: " + orders.size());
        } catch (Exception e) {
            System.out.println("Fetch orders failed: " + e.getMessage());
            e.printStackTrace();
        }

        return orders;
    }
}

