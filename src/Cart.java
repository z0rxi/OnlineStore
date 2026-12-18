import java.util.Arrays;

// Stores one quantity per catalogue product, in the same order as the catalogue.
public class Cart {
    // A quantity of zero means the product is absent from the cart.
    private final int[] quantities;

    public Cart(int size) {
        quantities = new int[size];
    }

    public int quantity(int index) {
        return quantities[index];
    }

    // Add to cart increases the existing quantity. Set quantity replaces it.
    public void update(int index, Product product, int value, boolean add) {
        if (value < 1 || value > 999)
            throw new IllegalArgumentException("Quantity must be between 1 and 999.");
        if (add)
            value += quantities[index];
        // Check the resulting quantity against stock before changing the cart.
        if (value > product.getStock())
            throw new IllegalArgumentException(product.getName() + " has only "
                + product.getStock() + " available.");
        quantities[index] = value;
    }

    public void remove(int index) {
        if (quantities[index] == 0)
            throw new IllegalArgumentException("This product is outside the cart.");
        quantities[index] = 0;
    }

    public void clear() {
        Arrays.fill(quantities, 0);
    }
}
