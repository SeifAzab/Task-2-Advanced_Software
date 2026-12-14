package food;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

/** Only job: store orders. */
@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final List<String> orders = new ArrayList<>();

    @Override
    public void save(String order) {
        orders.add(order);
    }

    @Override
    public List<String> findAll() {
        return List.copyOf(orders);
    }
}
