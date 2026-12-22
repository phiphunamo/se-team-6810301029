package th.ac.cdti.shop.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.HashMap;
import java.util.Map;
import th.ac.cdti.shop.Cart;
import th.ac.cdti.shop.Order;
import th.ac.cdti.shop.OrderList;
import th.ac.cdti.shop.OrderStatus;
import th.ac.cdti.shop.Product;

/** Step definitions for the three shop features. Cucumber makes a new object per scenario. */
public class ShopSteps {

  private final Map<String, Product> products = new HashMap<>();
  private final Map<Integer, Order> orders = new HashMap<>();
  private final Cart cart = new Cart();
  private final OrderList orderList = new OrderList();
  private String message;

  @Given("the shop sells {string} for {int} baht with {int} left")
  public void theShopSells(String name, int price, int stock) {
    products.put(name, new Product(name, price, stock));
  }

  /** Keeps the message of a refusal, so a Then step can check it. */
  @When("I add {int} {string} to the cart")
  public void addToTheCart(int quantity, String name) {
    try {
      cart.add(products.get(name), quantity);
    } catch (IllegalArgumentException refusal) {
      message = refusal.getMessage();
    }
  }

  @Then("the cart has {int} {string}")
  public void theCartHas(int quantity, String name) {
    assertThat(cart.quantityOf(products.get(name))).isEqualTo(quantity);
  }

  @Then("the cart total is {int} baht")
  public void theCartTotalIs(int total) {
    assertThat(cart.totalInBaht()).isEqualTo(total);
  }

  /** Puts a new, unpaid order in the shop. */
  @Given("order {int} of {int} baht is waiting for payment")
  public void orderIsWaitingForPayment(int number, int total) {
    Order order = new Order(number, total);
    orders.put(number, order);
    orderList.add(order);
  }

  @Given("order {int} of {int} baht is paid")
  public void orderIsPaid(int number, int total) {
    orderIsWaitingForPayment(number, total);
    promptPayConfirms(total, number);
  }

  /** The lambda stands in for the real PromptPay: it says yes to this order and amount only. */
  @When("PromptPay confirms {int} baht for order {int}")
  public void promptPayConfirms(int amount, int number) {
    orders.get(number).checkPayment((order, total) -> order == number && total == amount);
  }

  @When("PromptPay does not confirm the payment for order {int}")
  public void promptPayDoesNotConfirm(int number) {
    orders.get(number).checkPayment((order, total) -> false);
  }

  /** Keeps the message of a refusal, so a Then step can check it. */
  @When("the owner marks order {int} as shipped")
  public void theOwnerMarksAsShipped(int number) {
    try {
      orders.get(number).markShipped();
    } catch (IllegalStateException refusal) {
      message = refusal.getMessage();
    }
  }

  @Then("order {int} is {string}")
  public void orderIs(int number, String status) {
    assertThat(orders.get(number).status()).isEqualTo(OrderStatus.valueOf(status));
  }

  @Then("the To ship list shows only order {int}")
  public void theToShipListShowsOnly(int number) {
    assertThat(orderList.toShip()).extracting(Order::number).containsExactly(number);
  }

  @Then("the To ship list is empty")
  public void theToShipListIsEmpty() {
    assertThat(orderList.toShip()).isEmpty();
  }

  @Then("I see the message {string}")
  public void theMessageIs(String expected) {
    assertThat(message).isEqualTo(expected);
  }
}
