

package ExpenseTrackingPackage;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class User {
    // HashMap to store users by their userId
    private static HashMap<Integer, User> usersMap = new HashMap<>();
    
    // ArrayList to store all users
    private static ArrayList<User> usersList = new ArrayList<>();

    private int userId;
    private String username;
    private String password;
    private String email;

    // Constructor
    public User(int userId, String username, String password, String email) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Getters and setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Method to create a new user and add to both ArrayList and HashMap
    public static void createNewUser(String username, String password, String email) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "INSERT INTO Users (username, password, email) VALUES (?, ?, ?)", 
                     PreparedStatement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, email);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int userId = generatedKeys.getInt(1);
                        System.out.println("Account created successfully! Your User ID is: " + userId);

                        // Create a new User object and add it to the ArrayList and HashMap
                        User newUser = new User(userId, username, password, email);
                        usersList.add(newUser);
                        usersMap.put(userId, newUser);
                    }
                }
            } else {
                System.out.println("Failed to create account. Please try again.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Static method to get a user by userId
    public static User getUserById(int userId) {
        return usersMap.get(userId);
    }

    // Static method to display all users (optional, just for testing)
    public static void displayAllUsers() {
        for (User user : usersList) {
            System.out.println("User ID: " + user.getUserId() + ", Username: " + user.getUsername());
        }
    }
}