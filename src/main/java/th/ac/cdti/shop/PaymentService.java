package th.ac.cdti.shop;

/** The PromptPay service outside our system. The tests use a stand-in, not the real service. */
public interface PaymentService {

  /** Tells whether this amount has been paid for this order. */
  boolean isPaid(int orderNumber, int amountInBaht);
}
