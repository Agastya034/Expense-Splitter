package Data;
/**
 * An individual split for an individual user for a specific event. 
 * 
 */

public class IndividualSplit {
    private String username;
    //Stored in cents not dollars
    private long amountOwed;

    public IndividualSplit(String username, long amountOwed) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Must provide a username.");
        }
        this.username = username.trim();
        if (amountOwed <= 0) {
            throw new IllegalArgumentException("Invalid amount has to be more than $0.00.");
        }
        this.amountOwed = amountOwed;
    }

    public String getUsername() {
        return username;
    }

    public long getAmountOwed() {
        return amountOwed;
    }

    @Override
    public String toString() {
        return String.format("%s owes $%d.%02d", username, amountOwed / 100, amountOwed % 100);
    }
}