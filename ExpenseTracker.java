import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// Expense Class
class Expense {
    String category;
    double amount;
    String description;

    public Expense(String category, double amount, String description) {
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        return category + " - ₹" + amount + " - " + description;
    }
}

// Main Tracker Class
public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {
        loadExpensesFromFile();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total Expense");
            System.out.println("4. Filter by Category");
            System.out.println("5. Save & Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1 -> addExpense(sc);
                case 2 -> viewExpenses();
                case 3 -> viewTotalExpense();
                case 4 -> filterByCategory(sc);
                case 5 -> {
                    saveExpensesToFile();
                    System.out.println("Data saved. Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Add expense
    public static void addExpense(Scanner sc) {
        System.out.print("Enter category (Food, Travel, Shopping, etc.): ");
        String cat = sc.nextLine();

        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        expenses.add(new Expense(cat, amt, desc));
        System.out.println("Expense added!");
    }

    // View all expenses
    public static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        System.out.println("\nYour Expenses:");
        for (Expense e : expenses) {
            System.out.println("- " + e);
        }
    }

    // View total amount spent
    public static void viewTotalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        System.out.println("Total Expense: ₹" + total);
    }

    // Filter by category
    public static void filterByCategory(Scanner sc) {
        System.out.print("Enter category to filter: ");
        String cat = sc.nextLine();

        boolean found = false;
        System.out.println("\nExpenses in category: " + cat);

        for (Expense e : expenses) {
            if (e.category.equalsIgnoreCase(cat)) {
                System.out.println("- " + e);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    // Save to file
    public static void saveExpensesToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                bw.write(e.category + "," + e.amount + "," + e.description);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // Load expenses from file
    public static void loadExpensesFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 3);
                if (parts.length == 3) {
                    expenses.add(new Expense(parts[0], Double.parseDouble(parts[1]), parts[2]));
                }
            }
        } catch (IOException ignored) {
        }
    }
}
