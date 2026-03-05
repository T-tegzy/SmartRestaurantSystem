import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import creational.singleton.MenuManager;
import creational.factory.MenuItemFactory;
import behavioral.strategy.DiscountStrategy;
import behavioral.strategy.PercentageDiscount;
import structural.composite.CompositeMeal;
import structural.composite.Ingredient;
import model.MenuItem;
import dao.MenuDAO;
import java.sql.*;
import java.util.List;

public class SmartRestaurantTest {

    private MenuDAO dao;

    @BeforeEach
    void setup() {
        String url = "jdbc:h2:mem:testdb_" + System.nanoTime() + ";DB_CLOSE_DELAY=-1";

        dao = new MenuDAO(() -> {
            try {
                return DriverManager.getConnection(url);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        dao.createTable();
    }

    @Test
    void shouldReturnSameInstance() {
        MenuManager m1 = MenuManager.getInstance();
        MenuManager m2 = MenuManager.getInstance();
        assertSame(m1, m2);
    }

    @Test
    void factoryShouldCreateMenuItem() {
        MenuItem item = MenuItemFactory.createMenuItem("drink", "Coke", 5);
        assertNotNull(item);
        assertEquals("Coke", item.getName());
        assertEquals(5, item.getPrice(), 0.001);
    }

    @Test
    void percentageDiscountShouldApplyCorrectly() {
        DiscountStrategy strategy = new PercentageDiscount(10);
        double result = strategy.applyDiscount(200);
        assertEquals(180, result, 0.001);
    }

    @Test
    void compositeShouldCalculateTotalPrice() {
        CompositeMeal combo = new CompositeMeal("Combo");
        combo.add(new Ingredient("Burger", 50));
        combo.add(new Ingredient("Drink", 10));
        assertEquals(60, combo.getPrice(), 0.001);
    }

    @Test
    void shouldInsertAndRetrieveMenuItem() {
        dao.saveMenuItem("Burger Meal1", 65, "meal");

        List<MenuItem> items = dao.getAllMenuItems();

        assertEquals(1, items.size());
        assertEquals("Burger Meal1", items.get(0).getName());
        assertEquals(65, items.get(0).getPrice(), 0.001);
    }
}