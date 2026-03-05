package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DEFAULT_URL = "jdbc:sqlite:smartrestaurant.db";
    private static final String DB_URL_PROPERTY = "smartrestaurant.db.url";
    private static Connection connection = null;
    private static String activeUrl = null;

    private static String resolveUrl() {
        return System.getProperty(DB_URL_PROPERTY, DEFAULT_URL);
    }

    private static Connection openOrReuseConnection() throws SQLException {
        String configuredUrl = resolveUrl();

        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(configuredUrl);
            activeUrl = configuredUrl;
            return connection;
        }

        if (!configuredUrl.equals(activeUrl)) {
            connection.close();
            connection = DriverManager.getConnection(configuredUrl);
            activeUrl = configuredUrl;
        }

        return connection;
    }

    public static Connection connect() {
        try {
            connection = openOrReuseConnection();
            System.out.println("Connected to SQLite database.");
            return connection;

        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }

    public static Connection getConnection() throws SQLException {
        return openOrReuseConnection();
    }

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
            connection = null;
            activeUrl = null;
        }
    }

    public static void insertMenuItem(String name, int price) {

        String sql = "INSERT INTO menu(name, price) VALUES(?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, price);
            pstmt.executeUpdate();

            System.out.println("Menu item saved to database: " + name);

        } catch (Exception e) {
            System.out.println("Insert menu item failed: " + e.getMessage());
        }
    }

    public static void insertOrder(int total) {

        String sql = "INSERT INTO orders(total) VALUES(?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, total);
            pstmt.executeUpdate();

            System.out.println("Order saved to database.");

        } catch (Exception e) {
            System.out.println("Order insert failed: " + e.getMessage());
        }
    }

    public static boolean menuItemExists(String name) {
        String sql = "SELECT COUNT(*) FROM menu WHERE name = ?";
        
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            var rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            System.out.println("Check menu item failed: " + e.getMessage());
        }
        return false;
    }
}
