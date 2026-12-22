package th.ac.cdti.shop;

import java.util.ArrayList;
import java.util.List;

/** All orders of the shop, as the owner sees them (story S5). */
public class OrderList {

  private final List<Order> orders = new ArrayList<>();

  public void add(Order order) {
    orders.add(order);
  }

  /** Returns the orders that are paid but not shipped yet. */
  public List<Order> toShip() {
    return orders.stream().filter(order -> order.status() == OrderStatus.PAID).toList();
  }
}
