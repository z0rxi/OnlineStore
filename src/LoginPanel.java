import java.awt.BorderLayout;         // Positions the active page.
import java.awt.Font;                 // Styles the store title.
import java.awt.FlowLayout;           // Centers the sign-in form.
import java.util.Arrays;              // Clears the password copy.
import java.awt.GridLayout;           // Stacks the form controls.
import java.awt.event.ActionEvent;    // Represents a sign-in request.
import java.awt.event.ActionListener; // Handles button clicks and Enter presses.
import javax.swing.JButton;           // Creates the sign-in button.
import javax.swing.JLabel;            // Shows prompts and field names.
import javax.swing.JPanel;            // Groups the form controls.
import javax.swing.JPasswordField;    // Masks the password as the user types.
import javax.swing.JTextField;        // Accepts the username.

// Switches between sign-in and the shop.
public class LoginPanel extends JPanel implements ActionListener {
    private final Store store = new Store();                                     // Store shared across sign-ins.
    private final JPanel login = new JPanel();                                   // Form shown while signed out.
    private final JTextField username = new JTextField(24);                      // Account name entered by the user.
    private final JPasswordField password = new JPasswordField(24);              // Masked password input.
    private final JLabel message = new JLabel("Sign in as customer or seller."); // Sign-in instructions or feedback.
    private ShopPanel workspace;                                                 // Active shop panel while signed in.
    private ShopPanel customerPanel;                                             // Reusable customer screen.
    private ShopPanel sellerPanel;                                               // Reusable seller screen.

    // Builds and displays the sign-in form.
    public LoginPanel() {
        setLayout(new BorderLayout(0, 0));

        login.setLayout(new BorderLayout(0, 60));
        login.add(new JLabel(" "), BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new FlowLayout());
        JPanel form = new JPanel();
        form.setLayout(new GridLayout(7, 1, 0, 6));
        JLabel title = new JLabel("OnlineStore");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        form.add(title);
        form.add(message);
        form.add(new JLabel("Username"));
        form.add(username);
        form.add(new JLabel("Password"));
        form.add(password);
        JButton submit = new JButton("Sign in");
        form.add(submit);
        submit.addActionListener(this);
        password.addActionListener(this);
        center.add(form);
        login.add(center, BorderLayout.CENTER);
        add(login, BorderLayout.CENTER);
    }

    // Checks which panel can handle shop actions.
    public boolean isActivePanel(ShopPanel panel) {
        return workspace == panel;
    }

    // Checks credentials and opens the matching screen.
    @Override
    public void actionPerformed(ActionEvent event) {
        if (workspace != null)
            return;

        char[] entered = password.getPassword();
        User account = store.signIn(username.getText(), entered);
        Arrays.fill(entered, '\0');
        password.setText("");
        if (account == null) {
            message.setText("Check your username and password.");
            return;
        }

        username.setText("");
        if (account instanceof Customer) {
            if (customerPanel == null)
                customerPanel = new ShopPanel(this, store, account);
            workspace = customerPanel;
        } else {
            if (sellerPanel == null)
                sellerPanel = new ShopPanel(this, store, account);
            workspace = sellerPanel;
        }

        login.setVisible(false);
        workspace.startSession();
        showPage(workspace);
    }

    // Ends the session and restores the sign-in form.
    public void signOut(ShopPanel current) {
        if (workspace == current) {
            store.signOut();
            workspace.setVisible(false);
            workspace = null;
            message.setText("Signed out. Sign in to continue.");
            showPage(login);
        }
    }

    // Displays the requested panel in the window.
    private void showPage(JPanel page) {
        page.setVisible(true);
        add(page, BorderLayout.CENTER);
        validate();
        repaint();
    }
}
