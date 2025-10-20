import java.io.*;
import java.util.*;

/**
 * Expense Tracker Application
 * Developed by Harini R
 * Description: A console-based Java application to manage daily expenses.
 * Features: Add, View, Delete expenses, and view Category-wise summary.
 */
class Expense {
    String date, category, note;
    double amount;

    Expense(String date, String category, double amount, String note) {
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    @Override
    public String toString() {
        return date + "," + category + "," + amount + "," + note;
    }
}

public class ExpenseTracker {
    static final String FILE_NAME = "expenses.txt";

    // Method to add a new expense record
    public static void addExpense(Scanner sc) throws IOException {
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.next();
        System.out.print("Enter Category: ");
        String category = sc.next();
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine(); // consume newline
        System.out.print("Enter Note: ");
        String note = sc.nextLine();

        Expense e = new Expense(date, category, amount, note);
        FileWriter fw = new FileWriter(FILE_NAME, true);
        fw.write(e.toString() + "\n");
        fw.close();
        System.out.println("Expense added successfully.\n");
    }

    // Method to display all expenses
    public static void viewExpenses() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No expenses found.\n");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        double total = 0;
        System.out.println("------ Expense List ------");
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            System.out.println("Date: " + parts[0] + " | Category: " + parts[1] +
                               " | Amount: ₹" + parts[2] + " | Note: " + parts[3]);
            total += Double.parseDouble(parts[2]);
        }
        System.out.println("---------------------------");
        System.out.println("Total Expense: ₹" + total + "\n");
        br.close();
    }

    // Method to delete an expense by date
    public static void deleteExpense(Scanner sc) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No expenses found to delete.\n");
            return;
        }

        System.out.print("Enter Date of Expense to Delete (YYYY-MM-DD): ");
        String targetDate = sc.next();

        List<String> lines = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {
            if (!line.startsWith(targetDate)) {
                lines.add(line);
            } else {
                found = true;
            }
        }
        br.close();

        if (!found) {
            System.out.println("No expense found for that date.\n");
            return;
        }

        FileWriter fw = new FileWriter(FILE_NAME);
        for (String l : lines) {
            fw.write(l + "\n");
        }
        fw.close();
        System.out.println("Expense deleted successfully.\n");
    }

    // Method to show total expense per category
    public static void categorySummary() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No expenses found.\n");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        Map<String, Double> summary = new HashMap<>();

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            String category = parts[1];
            double amount = Double.parseDouble(parts[2]);
            summary.put(category, summary.getOrDefault(category, 0.0) + amount);
        }
        br.close();

        System.out.println("------ Category-Wise Summary ------");
        double grandTotal = 0;
        for (Map.Entry<String, Double> entry : summary.entrySet()) {
            System.out.println(entry.getKey() + " : ₹" + entry.getValue());
            grandTotal += entry.getValue();
        }
        System.out.println("-----------------------------------");
        System.out.println("Grand Total: ₹" + grandTotal + "\n");
    }

    // Main menu to handle user input
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=== Expense Tracker Menu ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Category Summary");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addExpense(sc);
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    deleteExpense(sc);
                    break;
                case 4:
                    categorySummary();
                    break;
                case 5:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }
}

