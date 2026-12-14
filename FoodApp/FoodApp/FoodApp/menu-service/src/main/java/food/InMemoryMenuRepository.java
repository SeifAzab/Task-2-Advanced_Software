package food;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

/** Only job: store and return menu prices. */
@Repository
public class InMemoryMenuRepository implements MenuRepository {
    private final Map<String, Double> menuPrices =
            new HashMap<>(Map.of("pizza", 120.0, "burger", 90.0));

    @Override
    public Double findPrice(String item) {
        return menuPrices.get(item);
    }
}
