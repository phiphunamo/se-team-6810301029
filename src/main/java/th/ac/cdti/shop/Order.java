package th.ac.cdti.shop;

/** One order. It starts Unpaid, becomes Paid (story S3) and then Shipped (story S5). */
public class Order {

  private final int number;
  private final int totalInBaht;
  private OrderStatus status = OrderStatus.UNPAID;

  /** Creates an unpaid order. */
  public Order(int number, int totalInBaht) {
    this.number = number;
    this.totalInBaht = totalInBaht;
  }

  public int number() {
    return number;
  }

  public OrderStatus status() {
    return status;
  }

  /** Asks the payment service about this order. It stays Unpaid until the service confirms. */
  public void checkPayment(PaymentService service) {
    if (status == OrderStatus.UNPAID && service.isPaid(number, totalInBaht)) {
      status = OrderStatus.PAID;
    }
  }

  /**
   * Marks this order as shipped.
   *
   * @throws IllegalStateException if the order is not Paid
   */
  public void markShipped() {
    if (status != OrderStatus.PAID) {
      throw new IllegalStateException("Only a paid order can be shipped");
    }
    status = OrderStatus.SHIPPED;
  }
}
