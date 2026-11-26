package Data;
/**
 * One settlement of the pay between two users.
 */
public class Pay {

    private final String from;    // username who pays 
    private final String to;      // username who gets paid 
    private final long amount;   
    public Pay(String from, String to, long amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }
    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public long getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format("%s pays %s $%d.%02d", from, to, amount / 100, amount % 100);
    }
}