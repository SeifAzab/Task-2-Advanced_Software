package food;

/** Abstraction: how the Orders team gets a price (does not care if it is HTTP). */
public interface MenuClient {
    /** @return the price, or null if the item is not on the menu */
    Double getPrice(String item);
}
