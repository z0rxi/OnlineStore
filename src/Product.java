// Stores the current stock and unit price in whole Kuwaiti dinars (KD).
public class Product {
    private final String name;
    private int price;
    private int stock;

    // Use the same price and stock rules for the starting inventory and later seller updates.
    public Product(String name, int price, int stock) {
        this.name = name;
        setPrice(price);
        setStock(stock);
    }

    public String getName() {
        return name;
    }

    public int getStock() {
        return stock;
    }

    public int getPrice() {
        return price;
    }

    public void setStock(int value) {
        if (value < 0 || value > 999)
            throw new IllegalArgumentException("Stock must be between 0 and 999.");
        stock = value;
    }

    // Price changes affect open carts. Existing receipts keep the prices saved at checkout.
    public void setPrice(int value) {
        if (value < 1 || value > 999)
            throw new IllegalArgumentException("Price must be 1 to 999 whole KD.");
        price = value;
    }
}
