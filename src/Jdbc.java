import java.sql.*;
import java.util.Scanner;
import java.sql.DriverManager;
import java.sql.Connection;


public class Jdbc {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testDB"; // DB URL
        String user = "root"; // MySQL username
        String password = ""; // MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to MySQL database!");

            Scanner sc = new Scanner(System.in);

            String sql = "INSERT INTO people (name, age, city) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);

            for (int i = 0; i < 5; i++) {
                System.out.print("\nEnter name: ");
                String name = sc.nextLine();

                System.out.print("Enter age: ");
                int age = sc.nextInt();
                sc.nextLine(); // clear newline

                System.out.print("Enter city: ");
                String city = sc.nextLine();

                pstmt.setString(1, name);
                pstmt.setInt(2, age);
                pstmt.setString(3, city);

                pstmt.executeUpdate();
                System.out.println("Data inserted successfully!");
            }

            sc.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}