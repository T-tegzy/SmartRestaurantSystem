package database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement()) {

            String createMenuTable = """
                CREATE TABLE IF NOT EXISTS menu (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    price INTEGER NOT NULL
                );
            """;

            String createOrderTable = """
                CREATE TABLE IF NOT EXISTS orders (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    total INTEGER NOT NULL
                );
            """;

            stmt.execute(createMenuTable);
            stmt.execute(createOrderTable);

            System.out.println("Tables created successfully.");

        } catch (Exception e) {
            System.out.println("Initialization error: " + e.getMessage());
        }
    }
}