package food;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

// Same outputs as the original monolith. The menu service is faked.
class OrderTest {
    private MockRestServiceServer menu;
    private OrderController controller;

    @BeforeEach
    void setUp() {
        RestTemplate rt = new RestTemplate();
        menu = MockRestServiceServer.createServer(rt);
        controller = new OrderController(rt, "http://menu:8081");
    }

    @Test
    void pizzaOrder() {
        menu.expect(requestTo("http://menu:8081/menu/price?item=pizza"))
            .andRespond(withSuccess("120.0", MediaType.APPLICATION_JSON));
        assertEquals("Order for pizza costs 120.0 EGP", controller.order("ali", "pizza"));
        assertEquals("ali:pizza", controller.getOrders().get(0));
    }

    @Test
    void burgerOrder() {
        menu.expect(requestTo("http://menu:8081/menu/price?item=burger"))
            .andRespond(withSuccess("90.0", MediaType.APPLICATION_JSON));
        assertEquals("Order for burger costs 90.0 EGP", controller.order("sara", "burger"));
    }

    @Test
    void notOnMenu() {
        menu.expect(requestTo("http://menu:8081/menu/price?item=sushi"))
            .andRespond(withSuccess());
        assertEquals("Error: not on the menu", controller.order("ali", "sushi"));
        assertTrue(controller.getOrders().isEmpty());
    }
}
