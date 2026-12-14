package food;

import org.junit.jupiter.api.Test;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

// Same outputs as the original monolith. Menu and storage are faked (no HTTP needed).
class OrderServiceTest {
    private final Map<String, Double> fakeMenu = Map.of("pizza", 120.0, "burger", 90.0);
    private final InMemoryOrderRepository repo = new InMemoryOrderRepository();
    private final OrderController controller =
            new OrderController(new OrderService(fakeMenu::get, repo));

    @Test
    void pizzaOrder() {
        assertEquals("Order for pizza costs 120.0 EGP", controller.order("ali", "pizza"));
        assertEquals("ali:pizza", repo.findAll().get(0));
    }

    @Test
    void burgerOrder() {
        assertEquals("Order for burger costs 90.0 EGP", controller.order("sara", "burger"));
    }

    @Test
    void notOnMenu() {
        assertEquals("Error: not on the menu", controller.order("ali", "sushi"));
        assertTrue(repo.findAll().isEmpty());
    }
}
