import dao.CategoryDAO;
import dao.ExpenseDAO;
import model.Expense;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseDAO expenseDAO = new ExpenseDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        while (true) {
            System.out.println("\n=== Expense Tracker ===");
            System.out.println("1. Add expense");
            System.out.println("2. View all expenses");
            System.out.println("3. Delete expense");
            System.out.println("4. Summary by category");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Title: ");
                        String title = sc.nextLine();
                        System.out.print("Amount: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        Map<Integer, String> cats = categoryDAO.getAll();
                        cats.forEach((id, name) -> System.out.println(id + ". " + name));
                        System.out.print("Category number: ");
                        int catId = Integer.parseInt(sc.nextLine());

                        System.out.print("Date (yyyy-mm-dd, Enter for today): ");
                        String d = sc.nextLine().trim();
                        LocalDate date = d.isEmpty() ? LocalDate.now() : LocalDate.parse(d);

                        System.out.print("Note (optional): ");
                        String note = sc.nextLine();

                        expenseDAO.add(new Expense(title, amount, catId, date, note));
                        System.out.println("Expense added.");
                    }
                    case 2 -> {
                        List<Expense> list = expenseDAO.getAll();
                        if (list.isEmpty()) System.out.println("No expenses yet.");
                        list.forEach(System.out::println);
                    }
                    case 3 -> {
                        System.out.print("Expense ID to delete: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.println(expenseDAO.delete(id) ? "Deleted." : "ID not found.");
                    }
                    case 4 -> {
                        Map<String, Double> totals = expenseDAO.totalByCategory();
                        if (totals.isEmpty()) System.out.println("No data yet.");
                        totals.forEach((name, total) -> System.out.println(name + ": ₹" + total));
                    }
                    case 5 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Use the date format yyyy-mm-dd.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}