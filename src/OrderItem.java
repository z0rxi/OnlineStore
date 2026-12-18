// Keeps a product's name, unit price, and quantity for a cart or receipt line.
public class OrderItem {
    private final String name;
    private final int price;
    private final int quantity;

    // Copy the product details so a saved receipt keeps the price charged at checkout.
    public OrderItem(Product product, int quantity) {
        name = product.getName();
        price = product.getPrice();
        this.quantity = quantity;
    }

    public int total() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return name + "   " + quantity + " x KD " + price + " = KD " + total();
    }
}
