import java.util.ArrayList;

// Handles catalogue edits, order delivery updates, and sales reports for the seller account.
public class Seller extends User {
    public Seller(String name) {
        super(name);
    }

    public String adjust(Product product, int value, boolean stock) {
        // The selected button decides whether the entered value changes stock or price.
        if (stock)
            product.setStock(value);
        else
            product.setPrice(value);
        return getName() + " updated " + product.getName() + ".";
    }

    public String advance(Order order) {
        order.advance();
        return order.toString();
    }

    // Subtract payments received from the total order value to find what customers still owe.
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
