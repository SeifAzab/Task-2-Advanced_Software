package food;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;

// Orders team: owns the orders data, asks the menu service for prices over HTTP
@SpringBootApplication
public class OrderApp {
    public static void main(String[] args) {
        SpringApplication.run(OrderApp.class, args);
    }

    @Bean
    RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

@RestController
class OrderController {
    private final RestTemplate http;
    private final String menuUrl;
    private final List<String> orders = new ArrayList<>();

    OrderController(RestTemplate http, @Value("${menu.service.url}") String menuUrl) {
        this.http = http;
        this.menuUrl = menuUrl;
    }

    @PostMapping("/orders")
    public String order(@RequestParam String customer, @RequestParam String item) {
        Double price = http.getForObject(menuUrl + "/menu/price?item={item}", Double.class, item);
        if (price == null) return "Error: not on the menu";
        orders.add(customer + ":" + item);
        return "Order for " + item + " costs " + price + " EGP";
    }

    List<String> getOrders() {
        return orders;
    }
}
