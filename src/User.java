// Provides a display name for both account roles.
public abstract class User {
    private final String name; // Name shown on receipts and reports.

    // Saves the name supplied by the account.
    public User(String name) {
        this.name = name;
    }

    // Returns the account's display name.
    public String getName() {
        return name;
    }
}
