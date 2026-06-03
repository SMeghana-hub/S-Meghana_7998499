//Task 32: Add and modify student data using JDBC.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class StudentDAO {

    String url = "jdbc:mysql://localhost:3306/college";
    String user = "root";
    String password = "Manisha@12"; // replace with your password

    // insert student
    public void insertStudent(int id, String name, int age) {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO students VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);

            ps.executeUpdate();

            System.out.println("Student inserted successfully");

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // update student
    public void updateStudent(int id, String name, int age) {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String query = "UPDATE students SET name=?, age=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);

            ps.executeUpdate();

            System.out.println("Student updated successfully");

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class JDBCInsertUpdate {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.insertStudent(4, "Anjali", 22);

        dao.updateStudent(4, "Anjali Sharma", 23);
    }
}
