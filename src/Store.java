import java.util.Arrays;
import java.util.ArrayList;

// Keeps the accounts, inventory, and orders in one session shared by both roles.
public class Store {
    // Keep products in a fixed order so cart quantities and buttons match the catalogue.
    private final Product[] products = {
        new Product("Headset", 5, 3), new Product("Mouse", 4, 6),
        new Product("Keyboard", 12, 4)
    };
    private final Customer customer = new Customer("Mohammad", products.length);
    private final Seller seller = new Seller("Seller");
    // Receipt numbers start at 1 and follow the order in which purchases were accepted.
    private final ArrayList<Order> orders = new ArrayList<Order>();

    // Both classroom demo accounts use the same password.
    private static final char[] DEMO_PASSWORD = {'1', '2', '3', '4'};
    // A null value means nobody is signed in.
    private User active;

    // Select the matching demo account. Invalid credentials return null.
    public User signIn(String username, char[] password) {
        if (active != null)
            throw new IllegalArgumentException("Sign out before changing accounts.");
        if (!Arrays.equals(password, DEMO_PASSWORD))
            return null;
        if ("customer".equals(username))
            active = customer;
        else if ("seller".equals(username))
            active = seller;
        return active;
    }

    // End the current login while keeping the same accounts, cart, inventory, and orders in memory.
    public void signOut() {
        active = null;
    }

    // Only the specified account can perform this action.
    private void require(User role) {
        if (active != role)
            throw new IllegalArgumentException("This action requires the correct account.");
    }

    // Either signed-in account can view catalogue details and the latest receipt number.
    private void requireCatalogue() {
        if (active == null)
            throw new IllegalArgumentException("Sign in as customer or seller.");
    }

    public String[] names() {
        requireCatalogue();
        String[] result = new String[products.length];
        for (int i = 0; i < products.length; i++)
            result[i] = products[i].getName();
        return result;
    }

    public String details(int index) {
        requireCatalogue();
        Product item = products[index];
        return "KD " + item.getPrice() + "   /   Available " + item.getStock();
    }

    // The latest receipt number equals the count of accepted orders, or zero if there are none.
    public int latestId() {
        requireCatalogue();
        return orders.size();
    }

    // Use current catalogue prices because the cart has yet to be checked out.
    public String summary() {
        require(customer);
        int sum = 0;
        for (int i = 0; i < products.length; i++)
            sum += customer.getCart().quantity(i) * products[i].getPrice();
        return "Cart total: KD " + sum;
    }

    public String cartLines() {
        require(customer);
        String text = "";
        boolean hasItems = false;
        for (int i = 0; i < products.length; i++) {
            int count = customer.getCart().quantity(i);
            if (count > 0) {
                hasItems = true;
                // Reuse the receipt-line format with the product's current price.
                text += new OrderItem(products[i], count) + "\n";
            }
        }
        if (!hasItems)
            return "Your cart is empty.";
        return text;
    }

    public String edit(int index, int value, boolean add) {
        require(customer);
        customer.getCart().update(index, products[index], value, add);
        return products[index].getName() + " updated. Quantity in cart: " + customer.getCart().quantity(index);
    }

    public String remove(int index) {
        require(customer);
        customer.getCart().remove(index);
        return "Removed " + products[index].getName() + ".";
    }

    public String adjust(int index, int value, boolean stock) {
        require(seller);
        return seller.adjust(products[index], value, stock);
    }

    public String checkout(int option) {
        require(customer);
        PaymentMethod payment;
        // These numbers match the positions in the payment menu on ShopPanel.
        switch (option) {
            case 0:
                payment = new CardPayment();
                break;
            case 1:
                payment = new CashOnDelivery();
                break;
            default: throw new IllegalArgumentException("Choose a payment method.");
        }
        // Update stock, history, and the cart only after the order passes validation.
        Order order = new Order(orders.size() + 1, customer, products, payment);
        Cart cart = customer.getCart();
        // Deduct the purchased quantities before clearing the cart that holds them.
        for (int i = 0; i < products.length; i++)
            products[i].setStock(products[i].getStock() - cart.quantity(i));
        orders.add(order);
        cart.clear();
        return order.toString();
    }

    // Check the receipt number before converting it to the list's zero-based index.
    private Order find(int id) {
        if (id < 1 || id > orders.size())
            throw new IllegalArgumentException("Unknown order ID. Use the number on the receipt.");
        return orders.get(id - 1);
    }

    // Show a saved receipt only to the customer who placed the order.
    public String track(int id) {
        require(customer);
        Order order = find(id);
        if (!order.belongsTo(customer))
            throw new IllegalArgumentException("Select your own order.");
        return order.toString();
    }

    public String advance(int id) {
        require(seller);
        return seller.advance(find(id));
    }

    public String report() {
        require(seller);
        return seller.report(orders);
    }
}
