import java.util.Arrays;    // Compares password characters.
import java.util.ArrayList; // Keeps orders in purchase order.

// Manages accounts, products, carts, and orders.
public class Store {
    private final Product[] products = {                                         // Catalogue shared by both roles.
        new Product("Headset", 5, 3), new Product("Mouse", 4, 6),
        new Product("Keyboard", 12, 4)
    };
    private final Customer customer = new Customer("Mohammad", products.length); // Demo account that owns the cart.
    private final Seller seller = new Seller("Seller");                          // Demo account that manages inventory.
    private final ArrayList<Order> orders = new ArrayList<Order>();              // Order history indexed by receipt number minus one.

    private static final char[] DEMO_PASSWORD = {'1', '2', '3', '4'};            // Password shared by both demo accounts.
    private User active;                                                         // Signed-in account, or null when signed out.

    // Checks credentials and returns the matching account.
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

    // Ends the session while keeping store data.
    public void signOut() {
        active = null;
    }

    // Checks that the required account is active.
    private void require(User role) {
        if (active != role)
            throw new IllegalArgumentException("This action requires the correct account.");
    }

    // Checks that someone is signed in.
    private void requireCatalogue() {
        if (active == null)
            throw new IllegalArgumentException("Sign in as customer or seller.");
    }

    // Lists product names for the shop buttons.
    public String[] names() {
        requireCatalogue();
        String[] result = new String[products.length];
        for (int i = 0; i < products.length; i++)
            result[i] = products[i].getName();
        return result;
    }

    // Formats a product's price and available stock.
    public String details(int index) {
        requireCatalogue();
        Product item = products[index];
        return "KD " + item.getPrice() + "   /   Available " + item.getStock();
    }

    // Returns the newest receipt number or zero.
    public int latestId() {
        requireCatalogue();
        return orders.size();
    }

    // Calculates the cart total at current prices.
    public String summary() {
        require(customer);
        int sum = 0;
        for (int i = 0; i < products.length; i++)
            sum += customer.getCart().quantity(i) * products[i].getPrice();
        return "Cart total: KD " + sum;
    }

    // Lists the products in the customer's cart.
    public String cartLines() {
        require(customer);
        String text = "";
        boolean hasItems = false;
        for (int i = 0; i < products.length; i++) {
            int count = customer.getCart().quantity(i);
            if (count > 0) {
                hasItems = true;
                text += new OrderItem(products[i], count) + "\n";
            }
        }
        if (!hasItems)
            return "Your cart is empty.";
        return text;
    }

    // Adds units or sets the cart quantity.
    public String edit(int index, int value, boolean add) {
        require(customer);
        customer.getCart().update(index, products[index], value, add);
        return products[index].getName() + " updated. Quantity in cart: " + customer.getCart().quantity(index);
    }

    // Removes a product from the cart.
    public String remove(int index) {
        require(customer);
        customer.getCart().remove(index);
        return "Removed " + products[index].getName() + ".";
    }

    // Applies a seller's stock or price change.
    public String adjust(int index, int value, boolean stock) {
        require(seller);
        return seller.adjust(products[index], value, stock);
    }

    // Creates the order, reduces stock, and clears the cart.
    public String checkout(int option) {
        require(customer);
        PaymentMethod payment;
        switch (option) {
            case 0:
                payment = new CardPayment();
                break;
            case 1:
                payment = new CashOnDelivery();
                break;
            default: throw new IllegalArgumentException("Choose a payment method.");
        }
        Order order = new Order(orders.size() + 1, customer, products, payment);
        Cart cart = customer.getCart();
        for (int i = 0; i < products.length; i++)
            products[i].setStock(products[i].getStock() - cart.quantity(i));
        orders.add(order);
        cart.clear();
        return order.toString();
    }

    // Looks up an order by receipt number.
    private Order find(int id) {
        if (id < 1 || id > orders.size())
            throw new IllegalArgumentException("Unknown order ID. Use the number on the receipt.");
        return orders.get(id - 1);
    }

    // Shows the customer's saved receipt.
    public String track(int id) {
        require(customer);
        Order order = find(id);
        if (!order.belongsTo(customer))
            throw new IllegalArgumentException("Select your own order.");
        return order.toString();
    }

    // Lets the seller update delivery progress.
    public String advance(int id) {
        require(seller);
        return seller.advance(find(id));
    }

    // Returns the seller's sales totals.
    public String report() {
        require(seller);
        return seller.report(orders);
    }
}
