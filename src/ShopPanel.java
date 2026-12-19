import java.awt.BorderLayout;         // Positions the main page sections.
import java.awt.Component;            // Lets a row hold different types of controls.
import java.awt.Font;                 // Styles headings and body text.
import java.awt.GridLayout;           // Arranges controls in equal cells.
import java.awt.event.ActionEvent;    // Identifies the clicked button.
import java.awt.event.ActionListener; // Handles shop button clicks.
import javax.swing.JButton;           // Creates product and action buttons.
import javax.swing.JComboBox;         // Lists payment choices.
import javax.swing.JLabel;            // Displays product details and messages.
import javax.swing.JPanel;            // Groups related shop controls.
import javax.swing.JScrollPane;       // Makes long results scrollable.
import javax.swing.JTextArea;         // Shows multiline results.
import javax.swing.JTextField;        // Accepts numbers from the user.

// Displays the shop controls for one account role.
public class ShopPanel extends JPanel implements ActionListener {
    private final Store store;                                                                                 // Shared catalogue and order data.
    private final LoginPanel host;                                                                             // Login screen that manages the session.
    private final boolean isCustomer;                                                                          // Selects the customer or seller controls.
    private final Font body = new Font("SansSerif", Font.PLAIN, 15);                                           // Font for regular text.
    private final Font heading = new Font("SansSerif", Font.BOLD, 18);                                         // Font for section titles.
    private final String[] names;                                                                              // Product names in catalogue order.
    private final JButton[] products;                                                                          // Buttons for selecting products.
    private final JLabel[] details;                                                                            // Price and stock labels for each product.
    private int selected;                                                                                      // Index of the selected product.
    private final JLabel summary = new JLabel();                                                               // Current cart total.
    private final JLabel selectedProduct = label("");                                                          // Name of the product being edited.
    private final JLabel activity = new JLabel("Ready");                                                       // Status of the last action.
    private final JComboBox<String> payment = new JComboBox<String>(new String[]{"Card", "Cash on delivery"}); // Payment method selector.
    private final JTextField quantity = new JTextField("1", 3);                                                // Units to add or set in the cart.
    private final JTextField value = new JTextField("3", 3);                                                   // New stock count or price.
    private final JTextField id = new JTextField("1", 3);                                                      // Receipt number for tracking or delivery updates.
    private final JTextArea overview = new JTextArea(10, 15);                                                  // Cart contents shown to the customer.
    private final JTextArea result = new JTextArea(10, 15);                                                    // Latest receipt, report, or message.
    private final JButton addItem = control("Add to cart");                                                    // Button to add more units.
    private final JButton replace = control("Set quantity");                                                   // Button to replace the cart quantity.
    private final JButton remove = control("Remove");                                                          // Button to remove the selected product.
    private final JButton checkout = control("Place order");                                                   // Button to place the order.
    private final JButton stock = control("Set stock");                                                        // Button to update available units.
    private final JButton price = control("Set price (KD)");                                                   // Button to change the unit price.
    private final JButton track = control("Track order");                                                      // Button to look up a receipt.
    private final JButton advance = control("Advance status");                                                 // Button to advance delivery.
    private final JButton report = control("Sales report");                                                    // Button to show sales totals.
    private final JButton logout = control("Sign out");                                                        // Button to return to sign-in.
    private final JButton exit = control("Exit");                                                              // Button to close the application.

    // Builds the shop for the signed-in role.
    public ShopPanel(LoginPanel host, Store store, User account) {
        this.host = host;
        this.store = store;
        isCustomer = account instanceof Customer;
        String role = isCustomer ? "Customer" : "Seller";
        names = store.names();
        products = new JButton[names.length];
        details = new JLabel[names.length];
        setLayout(new BorderLayout(18, 14));
        add(new JLabel(" "), BorderLayout.WEST);
        add(new JLabel(" "), BorderLayout.EAST);
        add(new JLabel(""), BorderLayout.NORTH);
        add(new JLabel(""), BorderLayout.SOUTH);
        JPanel page = stack();
        JPanel top = stack();
        JPanel header = stack();
        JLabel title = new JLabel(role + " panel");
        title.setFont(new Font("Serif", Font.BOLD, 32));
        header.add(title, BorderLayout.WEST);
        summary.setFont(body);
        header.add(summary, BorderLayout.CENTER);
        header.add(row(logout, exit), BorderLayout.EAST);
        top.add(header, BorderLayout.NORTH);
        page.add(top, BorderLayout.NORTH);
        JPanel feedback = output(activity, result);
        top.add(shelf(), BorderLayout.CENTER);
        JPanel columns = grid(1, 2);
        if (isCustomer) {
            columns.add(customerDesk());
            JPanel orders = stack();
            orders.add(row(label("Order ID"), id, track), BorderLayout.NORTH);
            orders.add(feedback, BorderLayout.CENTER);
            columns.add(orders);
        } else {
            columns.add(sellerDesk());
            columns.add(feedback);
        }
        page.add(columns, BorderLayout.CENTER);
        add(page, BorderLayout.CENTER);
    }

    // Resets inputs and reloads current store data.
    public void startSession() {
        selected = 0;
        quantity.setText("1");
        value.setText("3");
        id.setText(store.latestId() > 0 ? "" + store.latestId() : "1");
        activity.setText("Ready");
        if (isCustomer)
            result.setText("Choose a product or track an existing order.");
        else
            result.setText("Select a product to edit or advance an order by ID.");
        refresh();
    }

    // Creates a panel with space around its center.
    private JPanel stack() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(16, 12));
        return panel;
    }

    // Builds a grid of equally sized cells.
    private JPanel grid(int rows, int columns) {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(rows, columns, 10, 7));
        return panel;
    }

    // Places controls side by side.
    private JPanel row(Component... controls) {
        JPanel panel = grid(1, controls.length);
        for (Component control : controls)
            panel.add(control);
        return panel;
    }

    // Creates a button linked to this panel.
    private JButton control(String text) {
        JButton button = new JButton(text);
        button.setFont(body);
        button.addActionListener(this);
        return button;
    }

    // Creates a label with the heading font.
    private JLabel label(String text) {
        JLabel field = new JLabel(text);
        field.setFont(heading);
        return field;
    }

    // Builds a row of product cards.
    private JPanel shelf() {
        JPanel shelf = stack();
        shelf.add(label("Choose a product"), BorderLayout.NORTH);
        JPanel cards = grid(1, names.length);
        for (int i = 0; i < products.length; i++) {
            JPanel card = stack();
            products[i] = control(names[i]);
            products[i].setFont(heading);
            details[i] = new JLabel();
            details[i].setFont(body);
            card.add(products[i], BorderLayout.CENTER);
            card.add(details[i], BorderLayout.SOUTH);
            cards.add(card);
        }
        shelf.add(cards, BorderLayout.CENTER);
        return shelf;
    }

    // Pairs a heading with a scrollable display.
    private JPanel output(JLabel title, JTextArea text) {
        JPanel group = stack();
        title.setFont(heading);
        text.setEditable(false);
        text.setFont(body);
        group.add(title, BorderLayout.NORTH);
        group.add(new JScrollPane(text), BorderLayout.CENTER);
        return group;
    }

    // Groups cart and checkout controls.
    private JPanel customerDesk() {
        JPanel desk = stack();
        JPanel controls = grid(5, 1);
        quantity.setFont(body);
        payment.setFont(body);
        controls.add(selectedProduct);
        controls.add(row(new JLabel("Quantity"), quantity, addItem));
        controls.add(row(replace, remove));
        controls.add(label("Payment method"));
        controls.add(row(payment, checkout));
        desk.add(controls, BorderLayout.NORTH);
        desk.add(output(label("Mohammad's cart"), overview), BorderLayout.CENTER);
        return desk;
    }

    // Groups inventory and order controls.
    private JPanel sellerDesk() {
        JPanel desk = stack();
        JPanel controls = grid(5, 1);
        value.setFont(body);
        id.setFont(body);
        controls.add(selectedProduct);
        controls.add(row(new JLabel("New stock or price"), value));
        controls.add(row(stock, price));
        controls.add(row(label("Order ID"), id));
        controls.add(row(advance, report));
        desk.add(controls, BorderLayout.NORTH);
        return desk;
    }

    // Updates product details and the customer cart.
    private void refresh() {
        for (int i = 0; i < names.length; i++) {
            String status = store.details(i);
            if (i == selected) {
                status += "   /   Selected";
            }
            details[i].setText(status);
        }
        String section = isCustomer ? "Customer" : "Inventory";
        selectedProduct.setText(section + "   /   " + names[selected]);
        if (isCustomer) {
            overview.setText(store.cartLines());
            summary.setText(store.summary());
        }
    }

    // Reads a whole number or explains the input error.
    private int number(JTextField field, String name) {
        try {
            return Integer.parseInt(field.getText());
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Enter a whole number for " + name + ".");
        }
    }

    // Runs the store action for the clicked button.
    private String execute(Object source) {
        if (source == addItem || source == replace)
            return store.edit(selected, number(quantity, "quantity"), source == addItem);
        if (source == remove)
            return store.remove(selected);
        if (source == checkout) {
            String receipt = store.checkout(payment.getSelectedIndex());
            id.setText("" + store.latestId());
            return receipt;
        }
        if (source == stock || source == price)
            return store.adjust(selected, number(value, "new stock or price"), source == stock);
        if (source == track)
            return store.track(number(id, "order ID"));
        if (source == advance)
            return store.advance(number(id, "order ID"));
        if (source == report)
            return store.report();
        throw new IllegalArgumentException("Unknown action.");
    }

    // Handles navigation, selection, and action results.
    @Override
    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();
        if (!host.isActivePanel(this))
            return;
        if (source == logout) {
            host.signOut(this);
            return;
        }
        if (source == exit) {
            System.exit(0);
            return;
        }
        for (int i = 0; i < products.length; i++) {
            if (source == products[i]) {
                selected = i;
                refresh();
                return;
            }
        }
        String message;
        String status;
        try {
            message = execute(source);
            status = "Completed";
        } catch (IllegalArgumentException error) {
            message = error.getMessage();
            status = "Needs attention";
        }
        activity.setText(status + "   /   " + event.getActionCommand());
        refresh();
        result.setText(message);
        System.out.println(message);
    }
}
