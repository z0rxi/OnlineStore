import java.util.ArrayList;

// Stores the items and prices from checkout and tracks delivery and payment.
public class Order {
    private final int id;
    // Keep the customer account so tracking can check who placed the order.
    private final Customer owner;
    private final ArrayList<OrderItem> items = new ArrayList<OrderItem>();
    private final String method;
    // A card order can be paid before shipping. Cash stays pending until delivery.
    private PaymentResult payment;
    // New orders start at index 0, which is Placed.
    private int stage;
    private final String[] stages = {"Placed", "Shipped", "Delivered"};

    public Order(int id, Customer owner, Product[] products, PaymentMethod choice) {
        this.id = id;
        this.owner = owner;
        method = choice.toString();
        // Check current stock again because it may have changed since the customer edited the cart.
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
        // Process payment only after stock has been checked and the cart contains an item.
        payment = choice.process();
    }

    // Compare the customer accounts directly because display names can be shared.
    public boolean belongsTo(Customer customer) {
        return owner == customer;
    }

    public int total() {
        int sum = 0;
        for (OrderItem item : items)
            sum += item.total();
        return sum;
    }

    public boolean paid() {
        return payment == PaymentResult.PAID;
    }

    public void advance() {
        if (stage == 2)
            throw new IllegalArgumentException("Order #" + id + " already delivered.");
        stage++;
        // Reaching Delivered settles any cash payment still pending.
        if (stage == 2)
            payment = PaymentResult.PAID;
    }

    // Use the same receipt format for checkout, tracking, and delivery updates.
    @Override
    public String toString() {
        String text = "Order #" + id + "   |   " + owner.getName() + "   |   " + stages[stage];
        for (OrderItem item : items)
            text += "\n" + item;
        return text + "\nTotal KD " + total() + "   |   " + method + "   |   " + payment;
    }
}
