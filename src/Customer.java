// Keeps a shopping cart for one customer.
public class Customer extends User {
    private final Cart cart; // Cart retained between sign-ins.

    // Creates a cart sized to the catalogue.
    public Customer(String name, int size) {
        super(name);
        cart = new Cart(size);
    }

    // Returns the customer's current cart.
    public Cart getCart() {
        return cart;
    }
}
