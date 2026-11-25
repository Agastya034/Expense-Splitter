package Data;
import java.util.ArrayList;
/**
 * A set of people who share bills together. Each group has some bills and some member.
 */
public class Group {

    private final String label;                                    // the overall trip or occasion
    private final ArrayList<String> people = new ArrayList<>();   // usernames in the group
    private final ArrayList<Bill> bills = new ArrayList<>();
    private int nextBillId = 1;                                  // each bill in a group different id

    public Group(String label) {
        if (label == null || label.trim().isEmpty()) {
            throw new IllegalArgumentException("Must provide a label.");
        }
        this.label = label.trim();
    }

    public String getLabel() {
        return label;
    }

    public ArrayList<String> getPeople() {
        return new ArrayList<>(people);
    }

    public ArrayList<Bill> getBills() {
        return new ArrayList<>(bills);
    }

    /*
     *Adds a username to the group
     */
    public void addMember(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Must provide a username.");
        }
        username = username.trim();

        if (hasMember(username)) {
            throw new IllegalArgumentException(username + " is already included");
        }
        people.add(username);
    }

    public boolean hasMember(String username) {
        if (username == null) {
            return false;
        }
        for (String p : people) {
            if (p.equalsIgnoreCase(username.trim())) {
                return true;
            }
        }
        return false;
    }
     
    /*
     * Incase someone messes up a bill
     */
    public boolean removeBill(int id) {
        for (Bill x : bills) {
            if (x.getId() == id) {
                bills.remove(x);
                return true; 
            }
        }
        return false;
    }


    /**
     * Makes a new bill. Checks if the members in the bill are valid and that there are no duplicates.
     * Then if bill is valid adds it to the list of bills and increments the Bill ID so each group has a uniqie Bill ID.
     */
    public Bill createBill(String title, long amount, String paid, String reason, ArrayList<IndividualSplit> splits){
        Bill bill = new Bill(nextBillId, title, amount, paid, reason, splits);  
        if (!hasMember(bill.getPaid())) {
            throw new IllegalArgumentException(bill.getPaid() + " is not included in the group.");
        }
        for (int i = 0; i < splits.size(); i++) {
            for (int j = i + 1; j < splits.size(); j++) {
                if (splits.get(i).getUsername().equalsIgnoreCase(splits.get(j).getUsername())){
                    throw new IllegalArgumentException(splits.get(i).getUsername() + " is listed twice.");
                }
            }
        }
        for (IndividualSplit x : bill.getSplits()) {
            String name = x.getUsername();
            if (!hasMember(name)) {
                throw new IllegalArgumentException(name + " is not included in the group.");
            }
        }
        if (bill.valid()) {
            bills.add(bill);
            nextBillId++;
            return bill;
        }
        else {
            throw new IllegalArgumentException("The individual splits don't add up to the total.");
        }
    }
    /**
     * Prints the group like this:
     *
     * Label (X people, Y bills)
     * Group Members: X, Y, Z
     *
     * #1 Title - $90.00 (Who paid on Date)
     * Reason
     * X owes $30.00
     * Y owes $30.00
     * Z owes $30.00
     *
     * #2 Title - $20.00 (Who paid on Date)
     * Reason
     * X owes $10.00
     * Y owes $10.00
     */
    @Override
    public String toString() {
        String str = label + " (" + people.size() + " people, " + bills.size() + " bills)";
        str = str + "\nGroup Members: ";
        for (int i = 0; i < people.size(); i++) {
            if (i > 0) {                            
            str = str + ", ";                   
            }
            str = str + people.get(i).toString();
        }    
        for (Bill x : bills) {
            str = str + "\n" + "\n" + x.toString(); 
        }
        return str;
    }
}