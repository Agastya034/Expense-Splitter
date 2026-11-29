import Data.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

/**
 * This is the console for the expense splitter. 
 */
public class App {

    static Scanner in = new Scanner(System.in);
    static ArrayList<User> allUsers = new ArrayList<>();    // every account user 
    static ArrayList<Group> allGroups = new ArrayList<>();  // all groups
    static User loggedIn = null;                          // null means nobody has logged in

    public static void main(String[] args){
        StoreData.SaveData saved = StoreData.loadAndRead();
        allUsers = saved.savedUsers;
        allGroups = saved.savedGroups;
        IO.println("Welcome to Expense Splitter ");
        while (true) {
            IO.println();
            IO.println("1. Create Account");
            IO.println("2. Log in");
            IO.println("3. Quit");
            IO.println("4. Reset all data");
            IO.println();
            int answer = Choice("Type here: ");
            if (answer == 1) {
                createAccount();
                if (loggedIn != null) {
                    dashBoard();
                }
            } 
            else if (answer == 2) {
                login();
                if (loggedIn != null) {
                    dashBoard();
                }
            } 
            else if (answer == 3) {
                IO.println("Goodbye have a good day!");
                break;
            } 
            else if (answer == 4) {
                resetData();
            }
            else {
                IO.println("Pick one of the options.");
            }
        }
    }
    //creating an account
    static void createAccount() {
        IO.print("Create Username: ");
        String username = in.nextLine().trim();
        if (findUser(username) != null) {
            IO.println("Username already taken. Use a different one.");
            return;
        }
        IO.print("Create password (at least 5 characters long): ");
        String password = in.nextLine().trim();
        try {
            allUsers.add(new User(username, password));
            StoreData.saveAndStore(allUsers, allGroups);
            IO.println("Account has been created. You can now log in.");
            login();
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }
    }

    // login for a user
    static void login() {
        IO.print("Enter username: ");
        String username = in.nextLine().trim();
        IO.print("Enter password: ");
        String password = in.nextLine().trim();
        User x = findUser(username);
        if (x == null || !x.checkPassword(password)) {
            IO.println("Invalid username or password.");
            return;
        }
        loggedIn = x;
        IO.println(loggedIn.getUsername() + " successful log in.");
    }

    // resets everything
    static void resetData() {
        IO.print("This deletes all data. Type yes to confirm: ");
        String response = in.nextLine().trim();
        if (response.equalsIgnoreCase("yes")) {
            allUsers.clear();
            allGroups.clear();
            StoreData.saveAndStore(allUsers, allGroups);
            IO.println("All data has been erased.");
        }
        else {
            IO.println("Reset canceled.");
        }
    }



    //main dashboard
    static void dashBoard() {
        while (loggedIn != null) {
            IO.println();
            IO.println("-------------------------------------------");
            IO.println();
            IO.println("Logged in as " + loggedIn.getUsername());
            IO.println("1. Create a group");
            IO.println("2. Add a person to a group");
            IO.println("3. Add a bill");
            IO.println("4. Remove a bill");
            IO.println("5. View a group");
            IO.println("6. Settle up");
            IO.println("7. Log out");
            IO.println();
            int answer = Choice("Type here: ");
            IO.println();
            if (answer == 1) {
                createGroup();
            } else if (answer == 2) {
                addPerson();
            } else if (answer == 3) {
                addBill();
            } else if (answer == 4) {
                removeBills();
            } else if (answer == 5) {
                viewGroup();
            } else if (answer == 6) {
                showBalances();
            } else if (answer == 7) {
                IO.println("Logged out.");
                loggedIn = null;  //sets to null since nobody loggedIn now
            } else {
                IO.println("Invalid input. Pick one of the options.");
            }
        StoreData.saveAndStore(allUsers, allGroups);
        }
    }
    static void createGroup() {
        IO.print("Group name: ");
        String name = in.nextLine().trim();
        try {
            Group x = new Group(name);
            x.addPeople(loggedIn.getUsername());
            allGroups.add(x);
            IO.println("Created " + x.getLabel() + " Group.");
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }
    }

    static void addPerson() {
        Group x = pickGroup();
        if (x == null) {
            return;
        }
        IO.print("Enter username to add: ");
        String answer = in.nextLine().trim();
        User y = findUser(answer);
        if (y == null) {
            IO.println("Invalid account. Make sure account exists.");
            return;
        }
        try {
            x.addPeople(y.getUsername());
            IO.println("Successfully added " + y.getUsername() + " to " + x.getLabel() + " Group.");
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }
    }

    static void addBill() {
        Group x = pickGroup();
        if (x == null) {
            return;
        }
        IO.print("Enter title for the bill: ");
        String title = in.nextLine().trim();
        IO.print("Enter quick note of the bill: ");
        String reason = in.nextLine().trim();
        IO.print("Enter who paid: ");
        String paid = in.nextLine().trim();
        User y = findUser(paid);
        if (y != null) {
            paid = y.getUsername();
        }
        long amount = convertDollarToCents("Amount: $");
        IO.print("Names for everyone splitting it (separate by commas): ");
        String str = in.nextLine().trim();
        ArrayList<String> members = new ArrayList<>();
        if (str.isEmpty()) {
            members = x.getPeople();
        } else {
            for (String name : str.split(",")) {
                if (!name.trim().isEmpty()) {
                    User z = findUser(name.trim());
                    if (z == null) {
                        members.add(name.trim());
                    }
                    else {
                        members.add(z.getUsername());
                    }
                }
            }
        }
        if (members.isEmpty()) {
            IO.println("At least one person needed.");
            return;
        }
        IO.print("Split equally? (yes/no): ");
        String response = in.nextLine().trim();
        try {
            ArrayList<IndividualSplit> splits;
            while (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("no")) {
                IO.print("Type yes or no: ");
                response = in.nextLine().trim();
            }
            if (response.equalsIgnoreCase("yes")) {
                splits = equalSplits(members, amount);
            } else {
                splits = customSplits(members, amount);
            }
            Bill b = x.createBill(title, amount, paid, reason, splits);
            IO.println("Added bill:");
            IO.println(b);
        } 
        catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }
    }
    

    static void removeBills() {
        Group x = pickGroup();
        if (x == null) {
            return;
        }
        if (x.getBills().isEmpty()) {
            IO.println("No bills to remove");
            return;
        }
        IO.println(x);
        IO.println();
        int id = Choice("Give the id of the bill you want to remove: ");
        if (x.removeBill(id)) {
            IO.println("Successfully removed bill #" + id + ".");
        } else {
            IO.println("No bill with id " + id + ".");
        }
    }

    static void viewGroup() {
        Group x = pickGroup();
        if (x == null) {
            return;
        }
        IO.println();
        IO.println(x);
    }

    static void showBalances() {
        Group x = pickGroup();
        if (x == null) {
            return;
        }
        IO.println();
        IO.println("Balances:");
        LinkedHashMap<String, Long> balances = Calculator.getBalances(x);
        // Print each person balance and who owes what
        for (String name : balances.keySet()) {
            long net = balances.get(name);
            if (net > 0) {
                IO.println(name + " is owed " + convert(net));
            } 
            else if (net < 0) {
                IO.println(name + " owes " + convert(-net));
            } 
            else {
                IO.println(name + " is even");
            }
        }
        IO.println();
        IO.println("To settle up:");
        ArrayList<Pay> payments = Calculator.settleUp(x);
        // Print the payment needed to settle everything.
        for (Pay y : payments) {
            IO.println(y);
        }
        if (payments.isEmpty()) {
            IO.println("Everyone is settled up.");
        }
    }

    // Finds an user by its name
    static User findUser(String name) {
        for (User x : allUsers) {
            if (x.getUsername().equalsIgnoreCase(name.trim())) {
                return x;
            }
        }
        return null;
    }

    // Lists only the groups the logged-in user is in and returns the one they pick.
    static Group pickGroup() {
        ArrayList<Group> specificGroups = new ArrayList<>();
        for (Group x : allGroups) {
            if (x.hasPeople(loggedIn.getUsername())) {
                specificGroups.add(x);
            }
        }
        if (specificGroups.isEmpty()) {
            IO.println("You're not in any groups.");
            return null;
        }
        IO.println("Pick a group:");
        // Displays the number using (i+1) and the groups user is in
        for (int i = 0; i < specificGroups.size(); i++) {
            IO.println((i + 1) + ". " + specificGroups.get(i).getLabel());
        }
        int answer = Choice("Type here: ");
        IO.println();
        if (answer < 1 || answer > specificGroups.size()) {
            IO.println("That's an invalid choice.");
            return null;
        }
        return specificGroups.get(answer - 1);
    }

    /**
     * Read a line input and trims it. If crashes returns -1 so it can ask again.
     */
    static int Choice(String question) {
        IO.print(question);
        String str = in.nextLine().trim();
        try {
            return Integer.parseInt(str);
        } 
        catch (NumberFormatException e) {
            return -1;
        }
    }

    // convert the dollar amount to cents
    static long convertDollarToCents(String response) {
        while (true) {
            IO.print(response);
            String line = in.nextLine().trim().replace("$", "");
            try {
                double x = Double.parseDouble(line);
                if (x > 0) {
                    return Math.round(x * 100);
                }
                IO.println("The amount has to be more than $0.");
            } catch (NumberFormatException e) {
                IO.println("Type a valid input like ($0.00).");
            }
        }
    }

    // converts cents to dollars
    static String convert(long cents) {
        return String.format("$%d.%02d", cents / 100, cents % 100);
    }

    /**
     * Splits an amount equally. Leftover cents go to the first people
     */
    static ArrayList<IndividualSplit> equalSplits(ArrayList<String> people, long amount) {
        ArrayList<IndividualSplit> splits = new ArrayList<>();
        long even = amount / people.size();
        long leftover = amount % people.size();
        for (int i = 0; i < people.size(); i++) {
            long splitted = even;
            if (i < leftover) {
                //gives the first few people the leftover cents
                splitted = splitted + 1;
            }
            splits.add(new IndividualSplit(people.get(i), splitted));
        }
        return splits;
    }
    static ArrayList<IndividualSplit> customSplits(ArrayList<String> members, long amount) {
        ArrayList<IndividualSplit> splits = new ArrayList<>();
        for (String name : members) {
            long share = convertDollarToCents(name + "'s share: $");
            splits.add(new IndividualSplit(name, share));
        }
        return splits;
    }
}