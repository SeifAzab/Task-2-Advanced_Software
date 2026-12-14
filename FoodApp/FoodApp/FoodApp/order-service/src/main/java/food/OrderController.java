package food;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Only job: HTTP in/out. No logic, no storage, no HTTP client. */
@RestController
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/orders")
    public String order(@RequestParam String customer, @RequestParam String item) {
        return service.placeOrder(customer, item);
    }
}
