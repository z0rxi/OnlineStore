import java.util.ArrayList; // Supplies the order list for sales reports.

// Manages inventory, delivery updates, and sales reports.
public class Seller extends User {
    // Sets the seller's display name.
    public Seller(String name) {
        super(name);
    }

    // Changes the selected product's stock or price.
    public String adjust(Product product, int value, boolean stock) {
        if (stock)
            product.setStock(value);
        else
            product.setPrice(value);
        return getName() + " updated " + product.getName() + ".";
    }

    // Updates delivery progress and returns the receipt.
    public String advance(Order order) {
        order.advance();
        return order.toString();
    }

    // Summarizes sales, payments received, and amounts due.
    public String report(ArrayList<Order> orders) {
        long value = 0;
        long collected = 0;
        for (Order order : orders) {
            value += order.total();
            if (order.paid())
                collected += order.total();
        }
        return getName() + " / Sales report\nAccepted orders: " + orders.size()
            + "\nTotal cost of all orders: KD " + value
            + "\nAmount customers have paid: KD " + collected
            + "\nAmount customers still owe: KD " + (value - collected);
    }
}
