//Task 31: Connect to a local MySQL/SQLite database and retrieve data.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Manisha@12"; // your real password

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            System.out.println("Student Records:");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("name") + " - " +
                    rs.getInt("age")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

//how to run
//javac JdbcExample.java
//java -cp ".;D:\mysql-connector-j-9.7.0\mysql-connector-j-9.7.0.jar" JdbcExample
//for database name:college