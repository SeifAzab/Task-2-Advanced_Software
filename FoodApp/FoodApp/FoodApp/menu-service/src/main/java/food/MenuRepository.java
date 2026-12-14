package food;

/** Abstraction for menu data (Dependency Inversion). */
public interface MenuRepository {
    Double findPrice(String item);
}
