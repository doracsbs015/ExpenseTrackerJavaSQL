package ExpenseTrackingPackage;

import java.sql.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class myMainClass {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to Dora's Expense Tracker System!");

        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Already a User");
            System.out.println("2. New User");
            System.out.println("3. Admin");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int mainChoice = scanner.nextInt();
            scanner.nextLine();

            switch (mainChoice) {
                case 1:
                    existingUserMenu(scanner);
                    break;
                case 2:
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    User.createNewUser(username, password, email);
                    System.out.println("User created successfully!");
                    break;
                case 3:
                    adminLogin();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static void adminLogin() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        if (validateAdminLogin(username, password)) {
            adminMenu();
        } else {
            System.out.println("Invalid login credentials.");
        }
    }

    private static boolean validateAdminLogin(String username, String password) {
        Connection connection = DBConnection.getConnection();
        try {
            Statement stmt = connection.createStatement();
            String query = "SELECT * FROM admin WHERE username = '" + username + "' AND password = '" + password + "'";
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false; // Invalid credentials
    }

    private static void adminMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. View History");
            System.out.println("2. Exit to main menu");
            System.out.print("Please select an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    viewHistory();
                    break;
                case 2:
                    System.out.println("Exiting Admin Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void viewHistory() {
        Connection connection = DBConnection.getConnection();
        try {
            Statement stmt = connection.createStatement();

            String query = "SELECT u.user_id, u.username, e.expense_id, e.amount, e.description, c.category_name, \r\n"
                    + "       r.month, r.year, r.total_expense\r\n"
                    + "FROM Users u\r\n"
                    + "JOIN Expenses e ON u.user_id = e.user_id\r\n"
                    + "JOIN Categories c ON e.category_id = c.category_id\r\n"
                    + "JOIN Reports r ON u.user_id = r.user_id\r\n"
                    + "ORDER BY r.year DESC, r.month DESC;\r\n"; // Orders by most recent year and month

            ResultSet rs = stmt.executeQuery(query);

            // Process the result set
            while (rs.next()) {
                int userId = rs.getInt("user_id");
                String username = rs.getString("username");
                int expenseId = rs.getInt("expense_id");
                double amount = rs.getDouble("amount");
                String description = rs.getString("description");
                String categoryName = rs.getString("category_name");
                String month = rs.getString("month");
                String year = rs.getString("year");
                double totalExpense = rs.getDouble("total_expense");

                // Print the user and expense details along with report summary
                System.out.println("User ID: " + userId + ", Username: " + username + ", Expense ID: " + expenseId +
                        ", Amount: " + amount + ", Description: " + description +
                        ", Category: " + categoryName + ", Month: " + month + ", Year: " + year +
                        ", Total Expense: " + totalExpense);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void existingUserMenu(Scanner scanner) {
        System.out.println("\nUser Menu:");
        System.out.println("1. Add Expense");
        System.out.println("2. View by Category");
        System.out.println("3. Analyze Monthly");
        System.out.println("4. Back to Main");
        int choice = scanner.nextInt();
        scanner.nextLine();//-------------------------------------------------------------------

        switch (choice) {
            case 1:
                // Asking for each value separately
                System.out.print("Enter user ID: ");
                int userId = scanner.nextInt();
               // scanner.nextLine();//-------------------------------------------------------------------

                System.out.print("Enter amount: ");
                double amount = scanner.nextDouble();

                System.out.print("Enter description: ");
                // To handle multi-word description, we can consume the newline
                scanner.nextLine(); // Consume the leftover newline
                String description = scanner.nextLine();

                System.out.println("Available Categories:");
                Category.displayCategories();

                System.out.print("Enter category ID: ");
                int categoryId = scanner.nextInt();

                // Calling the method to add the expense
                Expense.addExpense(userId, amount, description, categoryId);
                break;
            case 2:
                System.out.print("Enter user ID: ");
                int user_id = scanner.nextInt();
                Expense.viewExpensesByCategory(user_id);
                break;
            case 3:
                System.out.print("Enter user ID and month: ");
                Expense.analyzeMonthlyExpense(scanner.nextInt(), scanner.nextInt());
                break;
            case 4:
                // Code to go back to the main menu
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
               
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}