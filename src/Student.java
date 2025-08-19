//public class Student {
//
//    String name ;
////   public Student(String name)
////   {
////       this.name=name;
////   }
//
//   public void printName()
//   {
//       System.out.println("Name : ");
//   }
//
//
//}
import java.sql.*;

public class Student {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database";
        String user = "root";
        String password = "your_password";

        try {
            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // SQL INSERT query
            String query = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

            // Create PreparedStatement
            PreparedStatement pst = con.prepareStatement(query);

            // Set values
            pst.setInt(1, 101);  // id
            pst.setString(2, "Binita");  // name
            pst.setInt(3, 20);  // age

            // Execute insert
            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Record inserted successfully!");
            }

            // Close connection
            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}