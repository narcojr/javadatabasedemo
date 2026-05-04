import java.sql.*;
import java.util.Scanner;

//this is our final program, sir hehehe

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/javadb";
        String user = "root";
        String password = "";

        while (true) {
            try {
                Scanner scanner = new Scanner(System.in);
                System.out.println("\nMAIN MENU");
                System.out.println("\n1. ADD STUDENT");
                System.out.println("2. DISPLAY RECORDS");
                System.out.println("3. EXIT");
                System.out.print("\nEnter your choice: ");
                int option = scanner.nextInt();
                scanner.nextLine();

                if (option == 1) {

                    String selectQuery = "SELECT studentid, lname, fname, mi FROM student";
                    String insertQuery = "INSERT INTO student (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";

                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection connection = DriverManager.getConnection(url, user, password);
                    Statement statement = connection.createStatement();
                    ResultSet resultSet = statement.executeQuery(selectQuery);

                    System.out.println("\nAdd a new student to the database.");
                    System.out.print("\nEnter Student ID: ");
                    String studentid = scanner.nextLine();
                    System.out.print("Enter Last Name: ");
                    String lname = scanner.nextLine();
                    System.out.print("Enter First Name: ");
                    String fname = scanner.nextLine();
                    System.out.print("Enter Middle Initial: ");
                    String mi = scanner.nextLine();

                    PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
                    preparedStatement.setString(1, studentid);
                    preparedStatement.setString(2, lname);
                    preparedStatement.setString(3, fname);
                    preparedStatement.setString(4, mi);

                    int rowsAffected = preparedStatement.executeUpdate();
                    if (rowsAffected > 0) {
                        System.out.println("\nSuccessfully added the student: " + studentid + ", " + lname + ", " + fname + " " + mi);
                    } else {
                        System.out.println("Failed to add the student.");
                    }

                    preparedStatement.close();
                    resultSet.close();
                    statement.close();
                    connection.close();

            } else if (option == 2){

                String selectQuery = "SELECT studentid, lname, fname, mi FROM student";

                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection connection = DriverManager.getConnection(url, user, password);
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(selectQuery);

                System.out.println("\nExisting Students in the database:");
                while (resultSet.next()) {   
                    String studentid = resultSet.getString("studentid");
                    String lname = resultSet.getString("lname");
                    String fname = resultSet.getString("fname");
                    String mi = resultSet.getString("mi");
                    System.out.println("Student ID: " + studentid + ", Last Name: " + lname + ", First Name: " + fname + ", MI: " + mi);
                }

                resultSet.close();
                statement.close();
                connection.close();

            } else if (option == 3){
                System.out.println("\nExiting the program. Goodbye!");
                break;
            } else {
                System.out.println("\nInvalid option. Please try again.");
            }

            } catch (ClassNotFoundException e) {
                System.out.println("MySQL JDBC Driver not found!");
                e.printStackTrace();
            } catch (SQLException e) {
                System.out.println("\nConnection failed!");
                e.printStackTrace();
            }
        }
    }
}

