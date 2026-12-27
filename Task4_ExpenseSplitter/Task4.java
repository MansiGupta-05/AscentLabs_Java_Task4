
import java.util.*;

public class Task4 {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Expense> expenses = new ArrayList<>();
    static ArrayList<String> members = new ArrayList<>();
    static HashMap<String, Double> balances = new HashMap<>();

    public static void main(String[] args) {

        System.out.println("----- MESS BILL SPLITTER ----");

        System.out.print("Enter number of members: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Enter member name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty() || members.contains(name)) {
                System.out.println("Invalid name! Try again.");
                i--;
                continue;
            }

            members.add(name);
            balances.put(name, 0.0);
        }

        int choice;

        do {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Balances");
            System.out.println("4. Show Settlements");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addExpense(); break;
                case 2: viewExpenses(); break;
                case 3: calculateBalances(); break;
                case 4:
                    calculateBalances();
                    showSettlements();
                    break;
                case 5: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    static void addExpense() {

        System.out.print("Who paid? ");
        String payer = sc.nextLine().trim();

        if (!balances.containsKey(payer)) {
            System.out.println("Member not found!");
            return;
        }

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        if (desc.trim().isEmpty() || amount <= 0) {
            System.out.println("Invalid expense details!");
            return;
        }

        expenses.add(new Expense(payer, desc, amount));
        System.out.println("Expense added!");
    }

    static void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found!");
            return;
        }

        for (Expense e : expenses) {
            System.out.printf("%s | %s | Rs. %.2f%n",
                    e.payer, e.description, e.amount);
        }
    }

    static void calculateBalances() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found!");
            return;
        }

        double total = 0;

        for (String name : members) {
            balances.put(name, 0.0);
        }

        for (Expense e : expenses) {
            total += e.amount;
            balances.put(e.payer, balances.get(e.payer) + e.amount);
        }

        double share = total / members.size();

        System.out.println("\n----- BALANCE SUMMARY -----");
        System.out.printf("Total: Rs. %.2f%n", total);
        System.out.printf("Each Share: Rs. %.2f%n", share);

        for (String name : members) {
            double balance = balances.get(name) - share;
            balances.put(name, balance);
            System.out.printf("%s : Rs. %.2f%n", name, balance);
        }
    }

    static void showSettlements() {

        ArrayList<String> debtors = new ArrayList<>();
        ArrayList<String> creditors = new ArrayList<>();

        for (String name : members) {
            double b = balances.get(name);

            if (b < -0.01)
                debtors.add(name);
            else if (b > 0.01)
                creditors.add(name);
        }

        int i = 0, j = 0;

        System.out.println("\n----- SETTLEMENT -----");

        while (i < debtors.size() && j < creditors.size()) {

            String d = debtors.get(i);
            String c = creditors.get(j);

            double payment = Math.min(-balances.get(d), balances.get(c));

            System.out.printf("%s pays %s : Rs. %.2f%n", d, c, payment);

            balances.put(d, balances.get(d) + payment);
            balances.put(c, balances.get(c) - payment);

            if (balances.get(d) >= -0.01) i++;
            if (balances.get(c) <= 0.01) j++;
        }
    }

    static class Expense {

        String payer, description;
        double amount;

        Expense(String payer, String description, double amount) {
            this.payer = payer;
            this.description = description;
            this.amount = amount;
        }
    }
}
