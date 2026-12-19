import java.util.ArrayList; // Stores the receipt lines.

// Tracks a purchase from checkout to delivery.
public class Order {
    private final int id;                                                  // Receipt number used for tracking.
    private final Customer owner;                                          // Customer who placed the order.
    private final ArrayList<OrderItem> items = new ArrayList<OrderItem>(); // Products and quantities saved at checkout.
    private final String method;                                           // Payment name printed on the receipt.
    private PaymentResult payment;                                         // Whether the customer has paid.
    private int stage;                                                     // Index of the current delivery stage.
    private final String[] stages = {"Placed", "Shipped", "Delivered"};    // Delivery stages in order.

    // Checks stock and records the purchase.
    public Order(int id, Customer owner, Product[] products, PaymentMethod choice) {
        this.id = id;
        this.owner = owner;
        method = choice.toString();
        for (int i = 0; i < products.length; i++) {
            int count = owner.getCart().quantity(i);
            if (count > products[i].getStock())
                throw new IllegalArgumentException("Check " + products[i].getName()
                    + ": only " + products[i].getStock() + " available.");
            if (count > 0)
                items.add(new OrderItem(products[i], count));
        }
        if (items.size() == 0)
            throw new IllegalArgumentException("Add a product before checkout.");
        payment = choice.process();
    }

    // Checks who placed the order.
    public boolean belongsTo(Customer customer) {
        return owner == customer;
    }

    // Adds up the saved receipt lines.
    public int total() {
        int sum = 0;
        for (OrderItem item : items)
            sum += item.total();
        return sum;
    }

    // Checks whether payment was received.
    public boolean paid() {
        return payment == PaymentResult.PAID;
    }

    // Moves to the next stage and settles cash on delivery.
    public void advance() {
        if (stage == 2)
            throw new IllegalArgumentException("Order #" + id + " already delivered.");
        stage++;
        if (stage == 2)
            payment = PaymentResult.PAID;
    }

    // Formats the receipt with the latest status.
    @Override
    public String toString() {
        String text = "Order #" + id + "   |   " + owner.getName() + "   |   " + stages[stage];
        for (OrderItem item : items)
            text += "\n" + item;
        return text + "\nTotal KD " + total() + "   |   " + method + "   |   " + payment;
    }
}
