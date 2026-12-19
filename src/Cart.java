import java.util.Arrays; // Resets all quantities at once.

// Tracks the products a customer plans to buy.
public class Cart {
    private final int[] quantities; // Units in the cart for each catalogue entry.

    // Creates one empty slot per product.
    public Cart(int size) {
        quantities = new int[size];
    }

    // Returns the units in the selected slot.
    public int quantity(int index) {
        return quantities[index];
    }

    // Adds or replaces units after checking stock.
    public void update(int index, Product product, int value, boolean add) {
        if (value < 1 || value > 999)
            throw new IllegalArgumentException("Quantity must be between 1 and 999.");
        if (add)
            value += quantities[index];
        if (value > product.getStock())
            throw new IllegalArgumentException(product.getName() + " has only "
                + product.getStock() + " available.");
        quantities[index] = value;
    }

    // Removes all units of one product.
    public void remove(int index) {
        if (quantities[index] == 0)
            throw new IllegalArgumentException("This product is outside the cart.");
        quantities[index] = 0;
    }

    // Empties the cart after checkout.
    public void clear() {
        Arrays.fill(quantities, 0);
    }
}
