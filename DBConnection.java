package ExpenseTrackingPackage;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	public class DBConnection {
	    private static final String URL = "jdbc:mysql://localhost:3306/ExpenseTracker";
	    private static final String USER = "root";
	    private static final String PASSWORD = "MySQLdora015$";

	    // Private constructor to prevent instantiation
	    private DBConnection() {}

	    // Method to establish and get the database connection
	    public static Connection getConnection() {
	        Connection connection = null;
	        try {
	            connection = DriverManager.getConnection(URL, USER, PASSWORD);
	            System.out.println("Database connection established successfully.");
	        } catch (SQLException e) {
	            System.err.println("Failed to establish database connection.");
	            e.printStackTrace();
	        }
	        return connection;
	    }

	    // Method to close the database connection
	    public static void closeConnection(Connection connection)throws SQLException {
	        if (connection != null) {
	            try {
	                connection.close();
	                System.out.println("Database connection closed successfully.");
	            } catch (SQLException e) {
	                System.err.println("Error closing database connection.");
	                e.printStackTrace();
	            }
	        }
	    }
	}


