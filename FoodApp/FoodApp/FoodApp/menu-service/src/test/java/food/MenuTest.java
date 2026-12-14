package food;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MenuTest {
    private final MenuController c = new MenuController(new InMemoryMenuRepository());

    @Test void pizzaPrice()  { assertEquals(120.0, c.price("pizza")); }
    @Test void burgerPrice() { assertEquals(90.0, c.price("burger")); }
    @Test void unknownItem() { assertNull(c.price("sushi")); }

    @Test
    void controllerWorksWithAnyRepository() {
        MenuController fake = new MenuController(item -> 50.0);
        assertEquals(50.0, fake.price("anything"));
    }
}
