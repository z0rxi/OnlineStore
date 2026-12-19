// Captures one product line for a cart or receipt.
public class OrderItem {
    private final String name;  // Product name shown on the line.
    private final int price;    // Unit price in KD when the line was created.
    private final int quantity; // Number of units on this line.

    // Copies product details to preserve the price.
    public OrderItem(Product product, int quantity) {
        name = product.getName();
        price = product.getPrice();
        this.quantity = quantity;
    }

    // Multiplies the unit price by the quantity.
    public int total() {
        return price * quantity;
    }

    // Formats the line for display.
    @Override
    public String toString() {
        return name + "   " + quantity + " x KD " + price + " = KD " + total();
    }
}
