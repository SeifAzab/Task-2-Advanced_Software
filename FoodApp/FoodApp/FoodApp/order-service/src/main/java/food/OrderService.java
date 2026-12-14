package food;

import org.springframework.stereotype.Service;

/** Only job: ordering business rules. Depends on abstractions only. */
@Service
public class OrderService {
    private final MenuClient menuClient;
    private final OrderRepository orders;

    public OrderService(MenuClient menuClient, OrderRepository orders) {
        this.menuClient = menuClient;
        this.orders = orders;
    }

    public String placeOrder(String customer, String item) {
        Double price = menuClient.getPrice(item);
        if (price == null) return "Error: not on the menu";
        orders.save(customer + ":" + item);
        return "Order for " + item + " costs " + price + " EGP";
    }
}
