package Data;
import java.util.ArrayList;
import java.util.LinkedHashMap;
/**
 * Calculates the balances and who owes whom how much.
 */
public class Calculator {

    /**
     * Give the name the same way it is in the group
     * Never throws exception just needed since method needs to return something. 
     * Won't throw because the username is guaranteed to be in the group through createBill()
     */
    private static String findMember(LinkedHashMap<String, Long> groupBalances, String username){
        for (String name : groupBalances.keySet()) {
            if (name.equalsIgnoreCase(username)) {
                return name;
            }
        }
        throw new IllegalArgumentException();
    }

    /**
     * Creates a LinkedHashMap that contains balances and updates them of all members in the group.
     * Names are the key and value is eithe rpostive (owed) or negative (owes) money.
     */
    public static LinkedHashMap<String, Long> getBalances(Group group){
        LinkedHashMap<String, Long> groupBalances = new LinkedHashMap<>();
        long y = 0;
        for (String member : group.getPeople()) {
            groupBalances.put(member, y);
        }
        for (Bill bill : group.getBills()) {
            String who = findMember(groupBalances, bill.getPaid());
            groupBalances.put(who, groupBalances.get(who) + bill.getAmount());
            for (IndividualSplit individual : bill.getSplits()) {
                String x = findMember(groupBalances, individual.getUsername());
                groupBalances.put(x, groupBalances.get(x) - individual.getAmountOwed());
            }
        }
        return groupBalances;
    }

    /**
     * Name of the person with the largest positive balance (who is owed the most)
     */
    private static String findBiggestCreditor(LinkedHashMap<String, Long> groupBalances) {
        String biggest = null;
        long most = 0;
        for (String name : groupBalances.keySet()) {
            if (groupBalances.get(name) > most) {
                biggest = name;
                most = groupBalances.get(name);
            }
        }
        return biggest;
    }

    /**
     * Name of the person with the most negative  balance (who owes the most)
     */
    private static String findBiggestDebtor(LinkedHashMap<String, Long> groupBalances) {
        String biggest = null;
        long least = 0;
        for (String name : groupBalances.keySet()) {
            if (groupBalances.get(name) < least) {
                biggest = name;
                least = groupBalances.get(name);
            }
        }
        return biggest;
    }

    /**
     * Makes a list of payments to settle for the group.
     * Each time the person who is owed the msot and the person who owes the most are amtched up and a payment is made
     * until everyone is at $0.00
     */
    public static ArrayList<Pay> settleUp(Group group) {
        LinkedHashMap<String, Long> groupBalances = getBalances(group);
        ArrayList<Pay> all = new ArrayList<>();
        while (true) {
            String high = findBiggestCreditor(groupBalances);
            String low = findBiggestDebtor(groupBalances);
            // Everything is settled
            if (high == null || low == null) {
                break;
            }
            long payTo = groupBalances.get(high);     // positive
            long payFrom = groupBalances.get(low); 
            long flip = -payFrom;               // flip negative to positive for comparision
            long amount = Math.min(payTo, flip);
            all.add(new Pay(low, high, amount));
            groupBalances.put(high, groupBalances.get(high) - amount);
            groupBalances.put(low, groupBalances.get(low) + amount);
        }
        return all;
    }

}