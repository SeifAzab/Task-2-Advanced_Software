package food;

import java.util.List;

/** Abstraction for order storage. */
public interface OrderRepository {
    void save(String order);
    List<String> findAll();
}
