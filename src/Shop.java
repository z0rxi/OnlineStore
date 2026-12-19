import javax.swing.JFrame; // Creates the main application window.

// Starts the desktop store.
public class Shop {
    // Opens the window with the sign-in form.
    public static void main(String[] args) {
        JFrame frame = new JFrame("OnlineStore");          // Create the window and set its title
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // End the application when window closes
        frame.add(new LoginPanel());                            // Creates the login panel and places it inside the frame
        frame.setSize(960, 620);                    // Window size
        frame.setVisible(true);                                 // Shows the finished window.
    }
}
