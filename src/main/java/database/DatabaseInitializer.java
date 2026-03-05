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
                    name TEXT NOT NULL UNIQUE,
                    price INTEGER NOT NULL,
                    type TEXT NOT NULL DEFAULT 'meal'
                );
            """;

            String createOrderTable = """
                CREATE TABLE IF NOT EXISTS orders (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    summary TEXT,
                    total REAL,
                    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
                );
            """;

            stmt.execute(createMenuTable);
            stmt.execute(createOrderTable);

            try {
                stmt.execute("ALTER TABLE menu ADD COLUMN type TEXT NOT NULL DEFAULT 'meal'");
            } catch (java.sql.SQLException ignored) {
                // Column already exists
            }

            try {
                stmt.execute("ALTER TABLE orders ADD COLUMN summary TEXT");
            } catch (java.sql.SQLException ignored) {
                // Column already exists
            }
            try {
                stmt.execute("ALTER TABLE orders ADD COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP");
            } catch (java.sql.SQLException ignored) {
                // Column already exists
            }

            // Update existing drink items to have correct type
            stmt.execute("UPDATE menu SET type = 'drink' WHERE name IN ('Coke', 'Pepsi', 'Fanta', 'Sprite', 'Water')");

            System.out.println("Tables created successfully.");

        } catch (Exception e) {
            System.out.println("Initialization error: " + e.getMessage());
        }
    }
}