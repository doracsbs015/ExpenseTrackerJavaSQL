package ExpenseTrackingPackage;

import java.io.*;
import java.util.*;

public class FileHandler {

    // Method to save expense records to the file
    public static void saveExpensesToFile(List<Expense> expenses) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/resources/expenses.txt"))) {
            for (Expense expense : expenses) {
                writer.write(expense.getUserId() + "," + expense.getAmount() + "," + expense.getCategoryId() + "," +
                        expense.getExpenseDate() + "," + expense.getDescription());
                writer.newLine();  // Adds a new line after each expense
            }
            System.out.println("Expenses saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving expenses: " + e.getMessage());
        }
    }

    // Method to load expenses from the file
    public static List<Expense> loadExpensesFromFile() {
        List<Expense> expenses = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/expenses.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] expenseData = line.split(",");
                int id = Integer.parseInt(expenseData[0]);
                double amount = Double.parseDouble(expenseData[1]);
                String category = expenseData[2];
                String date = expenseData[3];
                String description = expenseData[4];
                
                expenses.add(new Expense(id, amount, description, id));
            }
        } catch (IOException e) {
            System.out.println("Error while loading expenses: " + e.getMessage());
        }
        return expenses;
    }
}