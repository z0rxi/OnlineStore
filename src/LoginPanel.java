import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.FlowLayout;
import java.util.Arrays;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

// Switches between the sign-in form and the customer or seller panel in one window.
public class LoginPanel extends JPanel implements ActionListener {
    // Keep the same store for the life of the window so sign-out preserves store data.
    private final Store store = new Store();
    private final JPanel login = new JPanel();
    private final JTextField username = new JTextField(24);
    private final JPasswordField password = new JPasswordField(24);
    private final JLabel message = new JLabel("Sign in as customer or seller.");
    // Only the panel for the current account can handle shop actions.
    private ShopPanel workspace;
    // Create each role's panel on its first sign-in and reuse it on later sign-ins.
    private ShopPanel customerPanel;
    private ShopPanel sellerPanel;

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
        // Clicking Sign in or pressing Enter in the password field starts the same check.
        submit.addActionListener(this);
        password.addActionListener(this);
        center.add(form);
        login.add(center, BorderLayout.CENTER);
        add(login, BorderLayout.CENTER);
    }

    public boolean isActivePanel(ShopPanel panel) {
        return workspace == panel;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        if (workspace != null)
            return;
        char[] entered = password.getPassword();
        User account = store.signIn(username.getText(), entered);
        // Clear both the temporary password array and the form field after checking credentials.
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

    public void signOut(ShopPanel current) {
        if (workspace == current) {
            store.signOut();
            workspace.setVisible(false);
            workspace = null;
            message.setText("Signed out. Sign in to continue.");
            showPage(login);
        }
    }

    // Recalculate the layout and repaint after switching the window's central panel.
    private void showPage(JPanel page) {
        page.setVisible(true);
        add(page, BorderLayout.CENTER);
        validate();
        repaint();
    }
}
