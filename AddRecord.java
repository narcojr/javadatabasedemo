import java.sql.*;
import java.util.Scanner;

public class AddRecord {
    static String url      = "jdbc:mysql://localhost:3306/javadb";
    static String user     = "root";
    static String password = "";

    static String selectQuery = "SELECT studentid, lname, fname, mi FROM student";
    static String insertQuery = "INSERT INTO student (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url, user, password);

            System.out.println("Existing Students in the database:");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(selectQuery);

            while (resultSet.next()) {
                String sid   = resultSet.getString("studentid");
                String lname = resultSet.getString("lname");
                String fname = resultSet.getString("fname");
                String mi    = resultSet.getString("mi");
                System.out.println("Student ID: " + sid +
                                   ", Last Name: " + lname +
                                   ", First Name: " + fname +
                                   ", MI: " + mi);
            }

            resultSet.close();
            statement.close();

            System.out.println();
            System.out.println("Add a new student to the database.");

            System.out.print("Enter Student ID: ");
            String newId = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String newLname = scanner.nextLine();

            System.out.print("Enter First Name: ");
            String newFname = scanner.nextLine();

            System.out.print("Enter Middle Initial: ");
            String newMi = scanner.nextLine();

            PreparedStatement prepStmt = connection.prepareStatement(insertQuery);
            prepStmt.setString(1, newId);
            prepStmt.setString(2, newLname);
            prepStmt.setString(3, newFname);
            prepStmt.setString(4, newMi);
            prepStmt.executeUpdate();
            prepStmt.close();

            System.out.println("Successfully added the student: " +
                               newId + ", " + newLname + ", " + newFname + " " + newMi);

            connection.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
