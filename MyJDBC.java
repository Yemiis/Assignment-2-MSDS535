/*
Name:
Declaration: By submitting this assignment to GitHub, you certify that:
“I affirm that this submission is my own work and that I have neither given nor received unauthorized assistance on this assignment.”
*/

import java.sql.*;

public class MyJDBC {

    // CHANGE the password to whatever you set in MySQL
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "LOQ23!wel";

    public static void main(String[] args) {

        // Load driver 
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: JDBC Driver not found.");
            System.out.println("Make sure MySQL Connector/J is installed and in your classpath.");
            return;
        }

        // Connection + Statement closed automatically by try-with-resources
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             Statement stmt = con.createStatement()) {

            // Task 1: Create Employee table (safe to re-run
            String createTable =
                    "CREATE TABLE IF NOT EXISTS Employee (" +
                    "ID INT PRIMARY KEY, " +
                    "Name VARCHAR(60), " +
                    "BirthDate DATE, " +
                    "Salary FLOAT" +
                    ")";
            stmt.executeUpdate(createTable);

            // Optional: clear table so results are consistent each run
            stmt.executeUpdate("DELETE FROM Employee");

            // Task 2: Insert data (use PreparedStatement = safer)
            String insertSql = "INSERT INTO Employee (ID, Name, BirthDate, Salary) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                ps.setInt(1, 100);
                ps.setString(2, "Suresh");
                ps.setDate(3, Date.valueOf("1982-12-01"));
                ps.setFloat(4, 1000.50f);
                ps.executeUpdate();

                ps.setInt(1, 200);
                ps.setString(2, "Ramesh");
                ps.setDate(3, Date.valueOf("1982-12-02"));
                ps.setFloat(4, 2000.00f);
                ps.executeUpdate();

                ps.setInt(1, 300);
                ps.setString(2, "Prakash");
                ps.setDate(3, Date.valueOf("1982-12-03"));
                ps.setFloat(4, 3000.50f);
                ps.executeUpdate();
            }

            // Task 3: Display Employee table
            System.out.println("################### Employee ####################");
            printEmployeeTable(stmt);
            System.out.println("#################################################");

            // Task 4: Delete record where ID=200
            stmt.executeUpdate("DELETE FROM Employee WHERE ID = 200");

            // Task 5: Display updated table
            System.out.println("############### Employee Table After Deleting Entry Where ID=200################");
            printEmployeeTable(stmt);
            System.out.println("#################################################");

        } catch (SQLException e) {
            System.out.println("SQL ERROR occurred:");
            System.out.println("Message: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("ErrorCode: " + e.getErrorCode());
            e.printStackTrace();
        }
    }

    private static void printEmployeeTable(Statement stmt) throws SQLException {
        String selectSql = "SELECT ID, Name, BirthDate, Salary FROM Employee ORDER BY ID";
        try (ResultSet rs = stmt.executeQuery(selectSql)) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("Name");
                Date birthDate = rs.getDate("BirthDate");
                float salary = rs.getFloat("Salary");

                System.out.println("ID: " + id +
                        ", Name: " + name +
                        ", BirthDate: " + birthDate +
                        ", Salary: " + salary);
            }
        }
    }
}
