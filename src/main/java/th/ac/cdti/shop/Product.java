package th.ac.cdti.shop;

/** Something the shop sells: its name, price in whole baht and the number left in stock. */
public record Product(String name, int priceInBaht, int stock) {}
