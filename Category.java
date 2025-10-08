
package ExpenseTrackingPackage;

import java.sql.*;

public class Category {
    public static void displayCategories() {
        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM Categories")) {

            while (resultSet.next()) {
                int categoryId = resultSet.getInt("category_id");
                String categoryName = resultSet.getString("category_name");
                System.out.println("Category ID: " + categoryId + ", Name: " + categoryName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
