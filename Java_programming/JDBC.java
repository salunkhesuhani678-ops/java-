import java.sql.*;

public class JDBC {
    public static void main(String[] args) {
        try {
            // Step 1: Load the database driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Connect to the database
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/PPA", "root", "");

            // Step 3: Create Statement class object
            Statement stmt = con.createStatement();

            // Step 4: Execute the query
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            // Step 5: Display the result
            while (rs.next()) {
                System.out.println("Roll No: " + rs.getInt("RollNo"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("City: " + rs.getString("city"));
                System.out.println("Marks: " + rs.getInt("marks"));
                System.out.println("course: " + rs.getInt("course"));
               
              
            }

 

            // Step 6: Close resources
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e);
        }
    }
}
