// Keeps one cart per customer so its contents are available when they sign back in.
public class Customer extends User {
    private final Cart cart;

    public Customer(String name, int size) {
        super(name);
        cart = new Cart(size);
    }

    public Cart getCart() {
        return cart;
    }
}
