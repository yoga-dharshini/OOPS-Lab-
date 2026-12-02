
package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class Main {

    static final String URL =
        "jdbc:mysql://localhost:3306/student_details";

    static final String USER = "root";
    static final String PASSWORD = "";

    static final String QUERY = "SELECT  FROM student";

    public static void main(String[] args) {
    	System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("----------------------------");
        // Test Case 9: Check JDBC driver availability
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");


        } catch (ClassNotFoundException e) {

            System.out.println("ClassNotFoundException: JDBC Driver not available!");
            return;
        }

        // Establish database connection
        try (Connection con =
                 DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Database connected successfully!");

            // Execute SQL query
            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(QUERY)) {

                ResultSetMetaData metadata = rs.getMetaData();

                int columns = metadata.getColumnCount();

                boolean found = false;

                System.out.println("\nStudent Records:");
                System.out.println("--------------------------------");

                // Display column names
                for (int i = 1; i <= columns; i++) {
                    System.out.print(
                        metadata.getColumnName(i) + "\t");
                }

                System.out.println();
                System.out.println("--------------------------------");

                // Display records
                while (rs.next()) {

                    found = true;

                    for (int i = 1; i <= columns; i++) {
                        System.out.print(
                            rs.getString(i) + "\t");
                    }

                    System.out.println();
                }

                if (!found) {
                    System.out.println("No records found.");
                }

                System.out.println("--------------------------------");

            } catch (SQLException e) {

                // Test Cases 7 and 10
                if (e.getErrorCode() == 1146) {

                    System.out.println("SQL Exception: Table doesn't exist.");

                } else if (e.getErrorCode() == 1064) {

                    System.out.println("SQLSyntaxErrorException: SQL syntax error.");

                } else {

                    System.out.println("SQL Query Error: " + e.getMessage());
                }
            }

        } catch (SQLException e) {

            // Test Case 4: Incorrect username
            if ("28000".equals(e.getSQLState())) {

                System.out.println("Authentication failed / Access denied.");

            }
            // Test Case 5: Incorrect password
            else if (e.getErrorCode() == 1045) {

                System.out.println("Access denied for user.");

            }
            // Test Case 6: Incorrect database URL
            else if (e.getErrorCode() == 1049) {

                System.out.println("Connection failed: Unknown database.");

            }
            // Test Case 8: Database server stopped
            else if (e.getSQLState() != null &&
                     e.getSQLState().startsWith("08")) {

                System.out.println("Unable to connect to database server.");

            } else {

                System.out.println("Database connection failed!");
                e.printStackTrace();
            }
        }
    }
}
