package th.ac.cdti.shop;

import java.util.LinkedHashMap;
import java.util.Map;

/** The products one customer wants to buy, with the quantity of each (story S2). */
public class Cart {

  private final Map<Product, Integer> lines = new LinkedHashMap<>();

  /**
   * Adds a quantity of a product. When the cart would hold more than the stock, nothing changes.
   *
   * @throws IllegalArgumentException with the message "Only N left" if the stock is not enough
   */
  public void add(Product product, int quantity) {
    int wanted = quantityOf(product) + quantity;
    if (wanted > product.stock()) {
      throw new IllegalArgumentException("Only " + product.stock() + " left");
    }
    lines.put(product, wanted);
  }

  /** Returns how many of this product are in the cart, 0 when there are none. */
  public int quantityOf(Product product) {
    return lines.getOrDefault(product, 0);
  }

  /** Returns the price of everything in the cart. */
  public int totalInBaht() {
    int total = 0;
    for (Map.Entry<Product, Integer> line : lines.entrySet()) {
      total += line.getKey().priceInBaht() * line.getValue();
    }
    return total;
  }
}
