package Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * One shared Bill for a group.
 */
public class Bill {

    private final int id;                       // id number assigned by 1,2,3 ... so it never repeats
    private final String title;                 // What the bill was for
    private final String reason;                // Why the bill is there
    private final long amount;                  // in cents 
    private final String paid;                  // Who paid
    private final String date;                  // Year-Month-Day format
    private final List<IndividualSplit> splits;

    public Bill(int id, String title, String reason, long amount, String paid) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Must provide a title.");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Must provide a reason.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount has to be more than $0.00.");
        }
        if (paid == null || paid.trim().isEmpty()) {
            throw new IllegalArgumentException("Someone has to have paid.");
        }
        this.id = id;
        this.title = title.trim();
        this.reason = reason.trim();
        this.amount = amount;
        this.paid = paid.trim();
        this.date = LocalDate.now().toString();  // Automatically fills the current date in
        this.splits = new ArrayList<>();
    }

    public List<IndividualSplit> getSplits() {
        return splits;
    }

    public void addSplit(IndividualSplit split) {
        splits.add(split);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getReason() {
        return reason;
    }

    public long getAmount() {
        return amount;
    }

    public String getPaid() {
        return paid;
    }

    public String getDate() {
        return date;
    }

    /**
     * True only if the individual splits add up to the bill amount
     */
    public boolean valid() {
        long total = 0;
        for (IndividualSplit x : splits) {
            total = total + x.getAmountOwed();
        }
        return total == amount;
    }

    @Override
    public String toString() {
        String str = String.format("#%d %s - $%d.%02d (%s paid on %s)", id, title, amount / 100, amount % 100, paid, date) + "\n";
        str = str +reason;
        for (IndividualSplit x : splits) {
            str = str + "\n" + x;
        }
        return str;
    }
}