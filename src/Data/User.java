package Data;
/**
 * This class represents one person or one user from the class person using the app. A user is
 * represented by a username and a password. The password must be at least 5 characters long.
 * Specifically made for the log in process.
 */
public class User {

    private final String username;
    private final String password;

    public User(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        if (password == null || password.trim().isEmpty() || password.length() < 5) {
            throw new IllegalArgumentException("Password must be at least 5 characters long.");
        }
        // Trim so empty spaces don't count
        this.username = username.trim();
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String x) {
        return password.equals(x);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof User x)) {
            return false;
        }
        else {
            return this.username.equalsIgnoreCase(x.getUsername()); 
        }
    }

    @Override
    public int hashCode() {
        return username.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return username;
    }
}