package ExpenseTrackingPackage;
import CustomException.AmountCantBeNegative;

import java.sql.*;
import java.util.*;

public class Expense {
    // Encapsulation: Private fields
    private int expenseId;
    private int userId;
    private double amount;
    private String description;
    private int categoryId;
    private String expenseDate;

    // Constructor
    public Expense(int userId, double amount, String description, int categoryId) {
        this.setUserId(userId);
        this.setAmount(amount);
        this.setDescription(description);
        this.setCategoryId(categoryId);
    }

    // Add expense (Abstraction)
    public static void addExpense(int userId, double amount, String description, int categoryId) {
        try {
            // Check if the amount is negative
            if (amount < 0) {
            	
                // Throw the custom exception
                throw new AmountCantBeNegative("Amount cannot be negative.");
            }

            // Proceed with adding the expense if amount is valid
            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement insertStatement = connection.prepareStatement(
                         "INSERT INTO Expenses(user_id, amount, description, category_id, expense_date) VALUES (?, ?, ?, ?, NOW())")) {

                insertStatement.setInt(1, userId);
                insertStatement.setDouble(2, amount);
                insertStatement.setString(3, description);
                insertStatement.setInt(4, categoryId);

                int rowsInserted = insertStatement.executeUpdate();

                if (rowsInserted > 0) {
                    System.out.println("Expense added successfully!");
                    List<Expense> allExpenses = loadExpensesFromDatabase();
                    FileHandler.saveExpensesToFile(allExpenses);
                } else {
                    System.out.println("Failed to add expense. Please try again.");
                }
            }

        } catch (AmountCantBeNegative e) {
            // Handle the custom exception and print the message
            System.out.println("Error: " + e.getMessage());
        } catch (SQLException e) {
            // Handle SQL exceptions (e.g., database issues)
            e.printStackTrace();
        }
    }
    public static List<Expense> loadExpensesFromDatabase() {
        List<Expense> expenses = new ArrayList<>();
        
        // SQL query to fetch all expenses from the database
        String query = "SELECT * FROM Expenses";
        
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            // Loop through all the results
            while (resultSet.next()) {
                int expenseId = resultSet.getInt("expense_id");
                int userId = resultSet.getInt("user_id");
                double amount = resultSet.getDouble("amount");
                String description = resultSet.getString("description");
                int categoryId = resultSet.getInt("category_id");
                String expenseDate = resultSet.getString("expense_date");

                // Add each expense to the list
                Expense expense = new Expense(userId, amount, description, categoryId);
                expense.setExpenseId(expenseId); // Set expenseId after the object is created (from the DB)
                expense.setExpenseDate(expenseDate); // Set expenseDate as well
                expenses.add(expense);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return expenses;
    }
    // View expenses by category (Abstraction)
    public static void viewExpensesByCategory(int userId) {
        // Display categories first
        System.out.println("Available Categories:");
        Category.displayCategories();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the Category ID to view expenses: ");
            int categoryId = scanner.nextInt();
            scanner.nextLine();

            // Now query expenses by the selected category and user
            try (Connection connection = DBConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "SELECT * FROM Expenses WHERE category_id = ? AND user_id = ?")) {

                // Set the values for category ID and user ID in the query
                statement.setInt(1, categoryId);
                statement.setInt(2, userId);

                // Execute the query
                ResultSet resultSet = statement.executeQuery();

                boolean hasExpenses = false;
                List<Expense> expenses = new ArrayList<>();  // List to store the expenses

                while (resultSet.next()) {
                    hasExpenses = true;
                    int expenseId = resultSet.getInt("expense_id");
                    double amount = resultSet.getDouble("amount");
                    String description = resultSet.getString("description");
                    String expenseDate = resultSet.getString("expense_date");

                    // Create an expense object and add it to the list
                    Expense expense = new Expense(userId, amount, description, categoryId);
                    expense.setExpenseId(expenseId);  // Set expenseId
                    expense.setExpenseDate(expenseDate);  // Set expenseDate
                    expenses.add(expense);

                    // Display each expense related to the selected category for the user
                    System.out.println("Expense ID: " + expenseId + ", Amount: " + amount +
                            ", Description: " + description + ", Date: " + expenseDate);
                }

                // If no expenses found, inform the user
                if (!hasExpenses) {
                    System.out.println("No expenses found for the selected category and user.");
                } else {
                    // After displaying the expenses, save them to file
                    FileHandler.saveExpensesToFile(expenses);  // Save expenses to file
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
           finally {
            	scanner.close();
            }
        }
    }

    // Analyze monthly expense (Abstraction)
    public static void analyzeMonthlyExpense(int userId, int month) {
        // Display categories first
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT SUM(amount) AS total FROM Expenses WHERE user_id = ? AND MONTH(expense_date) = ?")) {

            statement.setInt(1, userId);
            statement.setInt(2, month);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                double totalExpense = resultSet.getDouble("total");
                System.out.println("Total expense for month " + month + ": " + totalExpense);
            } else {
                System.out.println("No expenses found for this month.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //getters setters
    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(String expenseDate) {
        this.expenseDate = expenseDate;
    }
}