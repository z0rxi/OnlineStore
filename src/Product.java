// Tracks the current price and stock of a catalogue item.
public class Product {
    private final String name; // Name shown in the shop.
    private int price;         // Unit price in whole KD.
    private int stock;         // Units available for purchase.

    // Checks the starting price and stock.
    public Product(String name, int price, int stock) {
        this.name = name;
        setPrice(price);
        setStock(stock);
    }

    // Returns the catalogue name.
    public String getName() {
        return name;
    }

    // Returns the available quantity.
    public int getStock() {
        return stock;
    }

    // Returns the current unit price.
    public int getPrice() {
        return price;
    }

    // Sets stock within the range of 0 to 999.
    public void setStock(int value) {
        if (value < 0 || value > 999)
            throw new IllegalArgumentException("Stock must be between 0 and 999.");
        stock = value;
    }

    // Sets a price between 1 and 999 KD.
    public void setPrice(int value) {
        if (value < 1 || value > 999)
            throw new IllegalArgumentException("Price must be 1 to 999 whole KD.");
        price = value;
    }
}
