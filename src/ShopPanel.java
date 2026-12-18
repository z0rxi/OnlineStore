import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

// Shows a shared product list with controls for either the customer or the seller.
public class ShopPanel extends JPanel implements ActionListener {
    private final Store store;
    private final LoginPanel host;
    private final boolean isCustomer;
    private final Font body = new Font("SansSerif", Font.PLAIN, 15);
    private final Font heading = new Font("SansSerif", Font.BOLD, 18);
    // The same index identifies a product in Store, its button, and its price and stock label.
    private final String[] names;
    private final JButton[] products;
    private final JLabel[] details;
    // Cart and inventory edits apply to the currently selected product.
    private int selected;
    private final JLabel summary = new JLabel();
    private final JLabel selectedProduct = label("");
    private final JLabel activity = new JLabel("Ready");
    // Keep these options in the same order as the payment choices in Store.checkout.
    private final JComboBox<String> payment = new JComboBox<String>(new String[]{"Card", "Cash on delivery"});
    private final JTextField quantity = new JTextField("1", 3);
    private final JTextField value = new JTextField("3", 3);
    private final JTextField id = new JTextField("1", 3);
    // Keep cart contents visible while the result area shows receipts or errors.
    private final JTextArea overview = new JTextArea(10, 15);
    private final JTextArea result = new JTextArea(10, 15);
    // The shared action listener compares the clicked button with these saved buttons.
    private final JButton addItem = control("Add to cart");
    private final JButton replace = control("Set quantity");
    private final JButton remove = control("Remove");
    private final JButton checkout = control("Place order");
    private final JButton stock = control("Set stock");
    private final JButton price = control("Set price (KD)");
    private final JButton track = control("Track order");
    private final JButton advance = control("Advance status");
    private final JButton report = control("Sales report");
    private final JButton logout = control("Sign out");
    private final JButton exit = control("Exit");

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
        // Customers see the cart and tracking controls. Sellers see inventory and order controls.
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

    // Reset the selection and messages, then refresh the panel with the current store data.
    public void startSession() {
        selected = 0;
        quantity.setText("1");
        value.setText("3");
        // Prefill the latest receipt number, or start at 1 before any order has been placed.
        id.setText(store.latestId() > 0 ? "" + store.latestId() : "1");
        activity.setText("Ready");
        if (isCustomer)
            result.setText("Choose a product or track an existing order.");
        else
            result.setText("Select a product to edit or advance an order by ID.");
        refresh();
    }

    // Use BorderLayout for sections that place controls above or beside the main content
    private JPanel stack() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(16, 12));
        return panel;
    }

    private JPanel grid(int rows, int columns) {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(rows, columns, 10, 7));
        return panel;
    }

    private JPanel row(Component... controls) {
        JPanel panel = grid(1, controls.length);
        for (Component control : controls)
            panel.add(control);
        return panel;
    }

    private JButton control(String text) {
        JButton button = new JButton(text);
        button.setFont(body);
        button.addActionListener(this);
        return button;
    }

    private JLabel label(String text) {
        JLabel field = new JLabel(text);
        field.setFont(heading);
        return field;
    }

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

    // Give receipts, messages, and cart contents a heading and a read-only area that can scroll
    private JPanel output(JLabel title, JTextArea text) {
        JPanel group = stack();
        title.setFont(heading);
        text.setEditable(false);
        text.setFont(body);
        group.add(title, BorderLayout.NORTH);
        group.add(new JScrollPane(text), BorderLayout.CENTER);
        return group;
    }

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

    // Refresh prices and stock for both roles. Only the customer sees cart contents and total.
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

    // Name the field in the error so the user knows which value to fix.
    private int number(JTextField field, String name) {
        try {
            return Integer.parseInt(field.getText());
        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Enter a whole number for " + name + ".");
        }
    }

    // Translate the clicked button and its inputs into a store operation.
    private String execute(Object source) {
        if (source == addItem || source == replace)
            return store.edit(selected, number(quantity, "quantity"), source == addItem);
        if (source == remove)
            return store.remove(selected);
        if (source == checkout) {
            String receipt = store.checkout(payment.getSelectedIndex());
            // Fill in the new receipt number so the customer can track the order right away.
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

    // Handle navigation and product selection before running an action that shows a result.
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
        // Print the same message that appears in the result area.
        System.out.println(message);
    }
}
