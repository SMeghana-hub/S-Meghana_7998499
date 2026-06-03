//Task 33: Simulate a money transfer between two accounts.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TransactionExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "Manisha@12"; // replace with your password

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            // disable auto commit
            con.setAutoCommit(false);

            int senderId = 1;
            int receiverId = 2;
            int amount = 1000;

            // debit money
            String debitQuery =
                "UPDATE accounts SET balance = balance - ? WHERE id = ?";

            PreparedStatement debitStmt =
                con.prepareStatement(debitQuery);

            debitStmt.setInt(1, amount);
            debitStmt.setInt(2, senderId);

            debitStmt.executeUpdate();

            // credit money
            String creditQuery =
                "UPDATE accounts SET balance = balance + ? WHERE id = ?";

            PreparedStatement creditStmt =
                con.prepareStatement(creditQuery);

            creditStmt.setInt(1, amount);
            creditStmt.setInt(2, receiverId);

            creditStmt.executeUpdate();

            // save transaction
            con.commit();

            System.out.println("Transaction Successful!");

            con.close();

        } catch (Exception e) {

            System.out.println("Transaction Failed!");
            System.out.println(e.getMessage());
        }
    }
}
