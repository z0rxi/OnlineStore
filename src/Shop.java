import javax.swing.JFrame;

// Starts the desktop app.
public class Shop {
    public static void main(String[] args) {
        JFrame frame = new JFrame("OnlineStore");
        // Closing the main window exits the app and ends the store session.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new LoginPanel());
        frame.setSize(960, 620);
        frame.setVisible(true);
    }
}
