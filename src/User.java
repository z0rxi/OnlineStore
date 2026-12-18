// Gives customers and sellers a display name for receipts and store messages.
public abstract class User {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
